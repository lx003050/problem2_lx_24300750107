circuit IFIDRegEnable :
  module IFIDRegEnable :
    input clock : Clock
    input reset : UInt<1>
    output io : { flip stall_in : UInt<1>, flip data_in : UInt<32>, data_out : UInt<32>}

    reg ifid_reg : UInt<32>, clock with :
      reset => (reset, UInt<32>("h1")) @[RegEnable.scala 15:25]
    node _ifid_reg_T = eq(io.stall_in, UInt<1>("h0")) @[RegEnable.scala 17:37]
    reg ifid_reg_r : UInt<32>, clock with :
      reset => (UInt<1>("h0"), ifid_reg_r) @[Reg.scala 16:16]
    when _ifid_reg_T : @[Reg.scala 17:18]
      ifid_reg_r <= io.data_in @[Reg.scala 17:22]
    ifid_reg <= ifid_reg_r @[RegEnable.scala 17:12]
    io.data_out <= ifid_reg @[RegEnable.scala 20:15]

