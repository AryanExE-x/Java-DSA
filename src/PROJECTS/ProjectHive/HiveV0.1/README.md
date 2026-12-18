Hive | Borrow a GPU
One laptop hosts both a web page and an AI image worker. A second laptop needs only a browser. The first milestone is a 480 × 310 sample that returns as a 1440 × 930 PNG. No AI API key, cloud account or Node.js needed.
1. Start on one computer
Extract the ZIP. Open the Hive folder containing hive.py. Use a 64-bit Python 3.12 installation from https://www.python.org/downloads/ on the worker. You need internet for the initial package installation. The model is already included.
Windows 10 or 11 (x64)
In File Explorer, open the Hive folder, click the address bar, type powershell and press Enter. Run one line at a time.
py -3.12 -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe hive.py
If py is missing, install the Python launcher with Python 3.12, reopen PowerShell and retry. If a DLL fails to load, check the Microsoft Visual C++ 2015–2022 x64 runtime and GPU driver.
Mac or Linux (CPU practice)
Open Terminal. Type cd followed by a space, drag the extracted Hive folder into Terminal and press Return.
python3.12 -m venv .venv
.venv/bin/python -m pip install -r requirements.txt
.venv/bin/python hive.py
Keep the terminal open. On the same machine visit http://127.0.0.1:8765 in Chrome. Copy the pairing key from the terminal, connect, then choose Upscale image. Drag the split line and download the result. Check the PNG dimensions. For a better look at fine detail, use a small photo with hair, feathers or fabric and zoom in.
2. Send the job from your Mac
Get the Windows owner's permission first. Use a private hotspot or isolated, trusted home network. HTTP sends the key and pictures unencrypted. Anyone with the key and network access can submit image jobs until the worker stops. Never expose this server to the internet or public event Wi-Fi. Use non-sensitive images only.

On Windows press Ctrl+C in the terminal to stop the local worker. In the same folder run this command.
.\.venv\Scripts\python.exe hive.py --lan
Allow Python through Windows Firewall only on a trusted Private network if prompted. Put both devices on that network. On your Mac, open the Network URL printed by Windows, including http:// and port 8765. Use the new key and run the sample. Confirm the Windows terminal logs a completed job. No installation on the Mac is required.

If you see multiple addresses, run ipconfig in a second PowerShell window and use the one matching the active Wi-Fi adapter's IPv4 address. The address 127.0.0.1 always means the current device. If the connection times out, check whether your Wi-Fi blocks communication between clients. Try a different private network. Keep the firewall enabled.
3. Turn on GPU inference
Stop the CPU worker with Ctrl+C. Try the following on a Windows computer with a DirectX 12 compatible GPU.
.\.venv\Scripts\python.exe hive.py --lan --gpu 0
This requests DirectML adapter 0 and performs a test inference at startup. On laptops with two GPUs, adapter 0 might be integrated. Try --gpu 1 if needed. In Task Manager > Performance check the GPU name and compute graphs while processing a 1024 × 1024 image. Short jobs can be hard to see. Confirm which adapter actually runs the job before claiming NVIDIA acceleration. The GPU handles inference. Image loading, color conversion and PNG encoding still use CPU.

If GPU setup fails, save the terminal error and rerun with just --lan. Clearly call this a remote CPU demo. For a fair timing test run the same photo three times per mode and compare the median worker time and the median total time separately. Small jobs can be faster on CPU.

Stop sharing with Ctrl+C. Disconnect in the browser only forgets the key in that page. Restarting the worker changes the key.
4. Where to edit
- index.html contains the interface, sample drawing and browser requests. Refresh the page after editing.
- hive.py serves the page. GET /status returns worker information. POST /upscale takes raw image bytes and returns a PNG. Both need X-Hive-Key. Restart Python after editing.
- requirements.txt lists the Python libraries. Windows uses the DirectML build of ONNX Runtime. Other platforms use the CPU build.
- sr.onnx is the unchanged ONNX Model Zoo super-resolution-10.onnx model. See https://github.com/onnx/models/tree/main/validated/vision/super_resolution/sub_pixel_cnn_2016 and LICENSE-model.txt (Apache 2.0). SHA-256 85f36ff88cc504a24af5e0602148bc56a8aa09a58eca8c0da2756f3e8186035e.
Scope and next steps
One job at a time. JPEG, PNG and WebP up to 8 MiB, 1,048,576 pixels and 4096 per side. Animated inputs use the first frame. Transparency is flattened onto white. The model predicts brightness at 3× resolution in overlapping tiles. Color channels use bicubic resizing. It can invent detail. Treat the output as a visual enhancement.

The displayed CPU and RAM percentages are system-wide. The dashboard identifies the requested engine and reports elapsed time, not GPU utilization. No images or history are intentionally saved on the worker. The shared key is a temporary access check, not a secure device identity. Before any public deployment add TLS, scoped authentication, request throttling, resource isolation and operational monitoring.

Day 1: verify one job locally, then over the network, then on DirectML.
Day 2: rehearse with a real photo, record timing data and capture a backup demo.
Day 3 if available: add a last-five-jobs table in the browser. Avoid storing photos.

A focused prompt for an AI coding assistant:
Read hive.py and index.html. Add a session-only history of the last five successful jobs with input and output dimensions, device, worker time and total time. Keep photos and pairing keys out of history. Preserve the existing pairing and download flow. Test a rejected key, a JPEG upload, a second job and a page refresh.