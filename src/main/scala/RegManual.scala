// Import core Chisel3 libraries
import chisel3._
import chisel3.util._
import chisel3.stage.ChiselStage  // Standard Chisel driver for new versions

// IF-ID pipeline register module (Fetch-Decode stage)
class IFIDRegManual(val dataWidth: Int) extends Module {
  val io = IO(new Bundle {
    val stall_in = Input(Bool())    // Stall signal: high = hold, low = update
    val data_in  = Input(UInt(dataWidth.W))  // Input data (configurable width)
    val data_out = Output(UInt(dataWidth.W)) // Output data
  })

  // Define register with reset value (1.U, can be changed to 0.U if needed)
  val ifid_reg = RegInit(1.U(dataWidth.W))

  // Clock edge logic: update register when stall_in is low
  when(!io.stall_in) {
    ifid_reg := io.data_in
  } // Otherwise branch omitted (Chisel registers hold value by default)

  // Output register value
  io.data_out := ifid_reg
}

// Main entry class (compatible with all Chisel3 versions, no deprecated APIs)
object IFIDRegManualMain extends App {
  // Generate Verilog for 32-bit IFID register
  // Use ChiselStage (replaces deprecated chisel3.Driver)
  val chiselStage = new ChiselStage()
  // Specify output directory for generated Verilog
  chiselStage.emitVerilog(
    new IFIDRegManual(32),
    Array("--target-dir", "generated_verilog")
  )

  // Print success message (English only, UTF-8 compliant)
  println(s" Successfully generated ${32}-bit IFID register Verilog code!")
  println("Output file path: problem_2/generated_verilog/IFIDRegManual.v")
}