circuit IFIDRegEnable :
  module IFIDRegEnable :
    input clock : Clock
    input reset : UInt<1>
    input io_stall_in : UInt<1>
    input io_data_in : UInt<32>
    output io_data_out : UInt<32>

    reg ifid_reg : UInt<32>, clock with :
      reset => (UInt<1>("h0"), ifid_reg) @[RegEnable.scala 15:25]
    node _ifid_reg_T = eq(io_stall_in, UInt<1>("h0")) @[RegEnable.scala 17:37]
    reg ifid_reg_r : UInt<32>, clock with :
      reset => (UInt<1>("h0"), ifid_reg_r) @[Reg.scala 16:16]
    node _GEN_0 = mux(_ifid_reg_T, io_data_in, ifid_reg_r) @[Reg.scala 16:16 17:{18,22}]
    io_data_out <= ifid_reg @[RegEnable.scala 20:15]
    ifid_reg <= mux(reset, UInt<32>("h1"), ifid_reg_r) @[RegEnable.scala 15:{25,25} 17:12]
    ifid_reg_r <= _GEN_0
