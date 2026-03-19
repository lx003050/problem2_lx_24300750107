// Import test dependencies
import chisel3._
import chiseltest._
import org.scalatest.freespec.AnyFreeSpec

// Test class for IFIDRegManual module
class IFIDRegManualTest extends AnyFreeSpec with ChiselScalatestTester {
  // Test case 1: Basic data update (stall_in = false)
  "IFIDRegManual should update data when stall is low" in {
    // Instantiate 32-bit IFID register for testing
    test(new IFIDRegManual(32)) { dut =>
      // Initial state check (reset value is 1.U)
      dut.io.data_out.expect(1.U(32.W))
      
      // Set stall to low (allow update) and input new non-negative data
      dut.io.stall_in.poke(false.B)
      dut.io.data_in.poke(0x12345678L.U(32.W))  // Correct Long literal format
      
      // Advance 1 clock cycle (register latches input)
      dut.clock.step()
      
      // Verify output matches input
      dut.io.data_out.expect(0x12345678L.U(32.W))
      
      // Update input to new non-negative value and step clock again
      dut.io.data_in.poke(0x76543210L.U(32.W))
      dut.clock.step()
      dut.io.data_out.expect(0x76543210L.U(32.W))
    }
  }

  // Test case 2: Data hold when stall is high
  "IFIDRegManual should hold data when stall is high" in {
    test(new IFIDRegManual(32)) { dut =>
      // First, set stall low and load initial non-negative data
      dut.io.stall_in.poke(false.B)
      dut.io.data_in.poke(0x0ABCDEF1L.U(32.W))
      dut.clock.step()
      dut.io.data_out.expect(0x0ABCDEF1L.U(32.W))
      
      // Set stall high (hold data) and change input
      dut.io.stall_in.poke(true.B)
      dut.io.data_in.poke(0x010FEDCBL.U(32.W))  // Fixed: L suffix directly after hex value
      
      // Advance multiple clock cycles
      for (_ <- 1 to 5) {
        dut.clock.step()
        // Verify output remains unchanged (stall is active)
        dut.io.data_out.expect(0x0ABCDEF1L.U(32.W))
      }
      
      // Disable stall and verify update again
      dut.io.stall_in.poke(false.B)
      dut.clock.step()
      dut.io.data_out.expect(0x010FEDCBL.U(32.W))  // Fixed syntax
    }
  }

  // Test case 3: Edge case - reset value verification
  "IFIDRegManual should initialize to reset value (1.U)" in {
    test(new IFIDRegManual(32)) { dut =>
      // No clock steps - check reset state directly
      dut.io.data_out.expect(1.U(32.W))
      
      // Even with input data, reset value holds before first clock
      dut.io.data_in.poke(0x0000FFFFL.U(32.W))
      dut.io.data_out.expect(1.U(32.W))
    }
  }
}