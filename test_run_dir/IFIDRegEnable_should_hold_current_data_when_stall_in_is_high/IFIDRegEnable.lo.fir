circuit IFIDRegEnable :
  module IFIDRegEnable :
    input clock : Clock
    input reset : UInt<1>
    input io_stall_in : UInt<1>
    input io_data_in : UInt<32>
    output io_data_out : UInt<32>

    reg ifid_reg : UInt<32>, clock with :
      reset => (UInt<1>("h0"), ifid_reg) @[RegEnable.scala 15:31]
    node _T = eq(io_stall_in, UInt<1>("h0")) @[RegEnable.scala 18:8]
    node _GEN_0 = mux(_T, io_data_in, ifid_reg) @[RegEnable.scala 18:22 19:14 15:31]
    io_data_out <= ifid_reg @[RegEnable.scala 23:15]
    ifid_reg <= mux(reset, UInt<32>("h1"), _GEN_0) @[RegEnable.scala 15:{31,31}]
