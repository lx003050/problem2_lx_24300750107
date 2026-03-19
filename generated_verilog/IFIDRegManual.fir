circuit IFIDRegManual :
  module IFIDRegManual :
    input clock : Clock
    input reset : UInt<1>
    output io : { flip stall_in : UInt<1>, flip data_in : UInt<32>, data_out : UInt<32>}

    reg ifid_reg : UInt<32>, clock with :
      reset => (reset, UInt<32>("h1")) @[Helloword.scala 15:25]
    node _T = eq(io.stall_in, UInt<1>("h0")) @[Helloword.scala 18:8]
    when _T : @[Helloword.scala 18:22]
      ifid_reg <= io.data_in @[Helloword.scala 19:14]
    io.data_out <= ifid_reg @[Helloword.scala 23:15]

