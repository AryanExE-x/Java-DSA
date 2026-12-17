module and_gate_tb;
reg a;
reg b;
wire y;

and_gate dut (
    .inp1(a),
    .inp2(b),
    .out(y)
);

initial begin
    a = 0; b = 0;
    #10 a = 0; b = 1;
    #10 a = 1; b = 0;
    #10 a = 1; b = 1;
end
endmodule