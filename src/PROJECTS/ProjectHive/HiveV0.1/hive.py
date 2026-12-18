"""Hive single-worker demo. Only share on an isolated, trusted network."""
import argparse
import io
import secrets
import socket
import time
from pathlib import Path
from threading import Lock

import numpy as np
import onnxruntime as ort
import psutil
import uvicorn
from fastapi import FastAPI, HTTPException, Request, Response
from fastapi.responses import HTMLResponse
from PIL import Image, ImageOps
from starlette.concurrency import run_in_threadpool

ROOT = Path(__file__).resolve().parent
app = FastAPI(docs_url=None, redoc_url=None, openapi_url=None)
key = secrets.token_hex(6)
busy = Lock()
limit = 8 * 1024 * 1024
ort.disable_telemetry_events()


def start_engine(adapter):
    options = ort.SessionOptions()
    options.log_severity_level = 3
    options.intra_op_num_threads = 4
    providers = ["CPUExecutionProvider"]
    if adapter is not None:
        if "DmlExecutionProvider" not in ort.get_available_providers():
            raise RuntimeError("DirectML unavailable. Use Windows x64 with the DirectML wheel or omit --gpu.")
        options.enable_mem_pattern = False
        options.execution_mode = ort.ExecutionMode.ORT_SEQUENTIAL
        options.add_free_dimension_override_by_name("batch_size", 1)
        options.add_session_config_entry("session.disable_cpu_ep_fallback", "1")
        providers = [("DmlExecutionProvider", {"device_id": adapter})]
    session = ort.InferenceSession(str(ROOT / "sr.onnx"), options, providers=providers)
    session.disable_fallback()
    if adapter is not None and session.get_providers()[0] != "DmlExecutionProvider":
        raise RuntimeError("Could not start DirectML. Retry without --gpu.")
    test = session.run(None, {"input": np.zeros((1, 1, 224, 224), np.float32)})[0]
    if test.shape != (1, 1, 672, 672):
        raise RuntimeError("Unexpected output size from sr.onnx.")
    return session


def enhance(raw):
    try:
        with Image.open(io.BytesIO(raw), formats=["JPEG", "PNG", "WEBP"]) as source:
            w, h = source.size
            if max(w, h) > 4096 or w * h > 1048576:
                raise HTTPException(413, "Use up to 1,048,576 pixels and 4096 per side.")
            rgba = ImageOps.exif_transpose(source).convert("RGBA")
            rgb = Image.new("RGB", rgba.size, "white")
            rgb.paste(rgba, mask=rgba.getchannel("A"))
    except (OSError, ValueError, SyntaxError, Image.DecompressionBombError) as exc:
        raise HTTPException(400, "Choose a valid JPEG, PNG or WebP image.") from exc

    y, cb, cr = rgb.convert("YCbCr").split()
    w, h = y.size
    # Each 224-pixel tile contributes its inner 208 pixels. Discard the
    # outer predictions so the convolution has context at tile boundaries.
    edge, step = 8, 208
    gray = np.asarray(y, dtype=np.float32) / 255
    padded = np.pad(gray, ((edge, edge + (-h) % step),
                           (edge, edge + (-w) % step)), mode="edge")
    out = np.empty((3*h, 3*w), np.uint8)
    for top in range(0, h, step):
        for left in range(0, w, step):
            tile = padded[top:top+224, left:left+224]
            data = np.ascontiguousarray(tile[None, None])
            result = engine.run(None, {"input": data})[0][0, 0]
            a, b = top*3, left*3
            part = out[a:a+step*3, b:b+step*3]
            margin = edge*3
            center = result[margin:margin+part.shape[0], margin:margin+part.shape[1]]
            part[:] = np.rint(np.clip(center, 0, 1)*255)
    colors = [c.resize((w*3, h*3), Image.Resampling.BICUBIC) for c in (cb, cr)]
    final = Image.merge("YCbCr", (Image.fromarray(out), *colors)).convert("RGB")
    buf = io.BytesIO()
    final.save(buf, format="PNG")
    return buf.getvalue()


def authorize(request):
    supplied = request.headers.get("X-Hive-Key", "")
    if not secrets.compare_digest(supplied.encode(), key.encode()):
        raise HTTPException(401, "Check the pairing key in the worker terminal.")


@app.get("/")
def home():
    return HTMLResponse((ROOT / "index.html").read_text(encoding="utf-8"),
                        headers={"Cache-Control": "no-store", "X-Frame-Options": "DENY"})


@app.get("/status")
async def status(request: Request):
    authorize(request)
    return {"host": socket.gethostname(), "engine": device, "cpu": psutil.cpu_percent(),
            "ram": psutil.virtual_memory().percent, "busy": busy.locked()}


@app.post("/upscale")
async def upscale(request: Request):
    authorize(request)
    if not busy.acquire(blocking=False):
        raise HTTPException(409, "Worker is busy. Try again shortly.")
    try:
        raw = bytearray()
        async for chunk in request.stream():
            if len(raw) + len(chunk) > limit:
                raise HTTPException(413, "Choose a file under 8 MiB.")
            raw.extend(chunk)
        start = time.perf_counter()
        png = await run_in_threadpool(enhance, raw)
        ms = round((time.perf_counter() - start) * 1000)
        print(f"Completed job on {device} in {ms} ms.", flush=True)
        return Response(png, media_type="image/png",
                        headers={"X-Worker-Ms": str(ms), "Cache-Control": "no-store"})
    finally:
        busy.release()


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description="Hive image worker")
    parser.add_argument("--lan", action="store_true", help="Share on a trusted private network")
    parser.add_argument("--gpu", type=int, help="Windows DirectML adapter number")
    args = parser.parse_args()
    device = "CPU" if args.gpu is None else f"DirectML adapter {args.gpu}"
    engine = start_engine(args.gpu)
    print(f"Hive ready on {device}\nLocal URL: http://127.0.0.1:8765")
    if args.lan:
        print("Unencrypted HTTP. Only share on a trusted private network.")
        try:
            for addr in socket.gethostbyname_ex(socket.gethostname())[2]:
                if not addr.startswith("127."):
                    print(f"Network URL: http://{addr}:8765")
        except OSError:
            print("Use your private IPv4 address with port 8765.")
    print(f"Pairing key: {key}", flush=True)
    uvicorn.run(app, host="0.0.0.0" if args.lan else "127.0.0.1", port=8765,
                access_log=False, proxy_headers=False)
