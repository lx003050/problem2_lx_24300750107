import chisel3._
import chisel3.util._
import chisel3.stage.ChiselStage

// 修复版：RegEnable 实现 IFID 流水寄存器
class IFIDRegEnable(val dataWidth: Int) extends Module {
  val io = IO(new Bundle {
    val stall_in = Input(Bool())    // Stall signal: high=hold, low=update
    val data_in  = Input(UInt(dataWidth.W))  // Configurable width input
    val data_out = Output(UInt(dataWidth.W)) // Configurable width output
  })

  // 核心修复：明确寄存器类型 + 确保复位值不被覆盖
  // 步骤1：定义带复位值的寄存器（复位值1.U，位宽dataWidth）
  val ifid_reg: UInt = RegInit(1.U(dataWidth.W))
  
  // 步骤2：用 Mux 替代 RegEnable，显式控制更新逻辑（低版本 Chisel 更稳定）
  when(!io.stall_in) {
    ifid_reg := io.data_in  // stall低：更新为输入值
  } // stall高：默认保持原值（无需else）

  // 输出寄存器值
  io.data_out := ifid_reg
}

// 主入口：生成 Verilog
object IFIDRegEnableMain extends App {
  val chiselStage = new ChiselStage()
  chiselStage.emitVerilog(
    new IFIDRegEnable(32),
    Array("--target-dir", "generated_verilog_regenable")
  )
  println("RegEnable version IFID register Verilog generated!")
}