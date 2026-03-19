module IFIDRegEnable(
  input         clock,
  input         reset,
  input         io_stall_in,
  input  [31:0] io_data_in,
  output [31:0] io_data_out
);
`ifdef RANDOMIZE_REG_INIT
  reg [31:0] _RAND_0;
  reg [31:0] _RAND_1;
`endif // RANDOMIZE_REG_INIT
  reg [31:0] ifid_reg; // @[RegEnable.scala 15:25]
  wire  _ifid_reg_T = ~io_stall_in; // @[RegEnable.scala 17:37]
  reg [31:0] ifid_reg_r; // @[Reg.scala 16:16]
  assign io_data_out = ifid_reg; // @[RegEnable.scala 20:15]
  always @(posedge clock) begin
    if (reset) begin // @[RegEnable.scala 15:25]
      ifid_reg <= 32'h1; // @[RegEnable.scala 15:25]
    end else begin
      ifid_reg <= ifid_reg_r; // @[RegEnable.scala 17:12]
    end
    if (_ifid_reg_T) begin // @[Reg.scala 17:18]
      ifid_reg_r <= io_data_in; // @[Reg.scala 17:22]
    end
  end
// Register and memory initialization
`ifdef RANDOMIZE_GARBAGE_ASSIGN
`define RANDOMIZE
`endif
`ifdef RANDOMIZE_INVALID_ASSIGN
`define RANDOMIZE
`endif
`ifdef RANDOMIZE_REG_INIT
`define RANDOMIZE
`endif
`ifdef RANDOMIZE_MEM_INIT
`define RANDOMIZE
`endif
`ifndef RANDOM
`define RANDOM $random
`endif
`ifdef RANDOMIZE_MEM_INIT
  integer initvar;
`endif
`ifndef SYNTHESIS
`ifdef FIRRTL_BEFORE_INITIAL
`FIRRTL_BEFORE_INITIAL
`endif
initial begin
  `ifdef RANDOMIZE
    `ifdef INIT_RANDOM
      `INIT_RANDOM
    `endif
    `ifndef VERILATOR
      `ifdef RANDOMIZE_DELAY
        #`RANDOMIZE_DELAY begin end
      `else
        #0.002 begin end
      `endif
    `endif
`ifdef RANDOMIZE_REG_INIT
  _RAND_0 = {1{`RANDOM}};
  ifid_reg = _RAND_0[31:0];
  _RAND_1 = {1{`RANDOM}};
  ifid_reg_r = _RAND_1[31:0];
`endif // RANDOMIZE_REG_INIT
  `endif // RANDOMIZE
end // initial
`ifdef FIRRTL_AFTER_INITIAL
`FIRRTL_AFTER_INITIAL
`endif
`endif // SYNTHESIS
endmodule
