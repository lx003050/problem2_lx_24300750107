import chisel3._
import chiseltest._
import org.scalatest.freespec.AnyFreeSpec

// Test class for IFIDRegEnable module (RegEnable implementation)
class IFIDRegEnableTest extends AnyFreeSpec with ChiselScalatestTester {

  // Test 1: Update data when stall is low (normal pipeline flow)
  "IFIDRegEnable should latch new data when stall_in is low" in {
    test(new IFIDRegEnable(32)) { dut =>
      // Check reset value (should be 1.U)
      dut.io.data_out.expect(1.U(32.W))

      // Set stall low and apply new input
      dut.io.stall_in.poke(false.B)
      dut.io.data_in.poke(0x12345678L.U(32.W))
      
      // Step clock to latch the input
      dut.clock.step()
      
      // Verify output matches the input (one cycle delay)
      dut.io.data_out.expect(0x12345678L.U(32.W))

      // Update input again while stall is low
      dut.io.data_in.poke(0x76543210L.U(32.W))
      dut.clock.step()
      dut.io.data_out.expect(0x76543210L.U(32.W))
    }
  }

  // Test 2: Hold data when stall is high (stall condition)
  "IFIDRegEnable should hold current data when stall_in is high" in {
    test(new IFIDRegEnable(32)) { dut =>
      // First load initial data with stall low
      dut.io.stall_in.poke(false.B)
      dut.io.data_in.poke(0x0ABCDEF1L.U(32.W))
      dut.clock.step()
      dut.io.data_out.expect(0x0ABCDEF1L.U(32.W))

      // Set stall high and change input (should not affect output)
      dut.io.stall_in.poke(true.B)
      dut.io.data_in.poke(0x010FEDCBL.U(32.W))
      
      // Step multiple cycles to confirm hold behavior
      for (_ <- 1 to 5) {
        dut.clock.step()
        dut.io.data_out.expect(0x0ABCDEF1L.U(32.W))
      }

      // Release stall and verify new data is latched
      dut.io.stall_in.poke(false.B)
      dut.clock.step()
      dut.io.data_out.expect(0x010FEDCBL.U(32.W))
    }
  }

  // Test 3: Verify reset value is 1.U (initial state)
  "IFIDRegEnable should initialize to reset value 1.U" in {
    test(new IFIDRegEnable(32)) { dut =>
      // No clock steps: check reset state directly
      dut.io.data_out.expect(1.U(32.W))
      
      // Input change should not affect output before first clock edge
      dut.io.data_in.poke(0x0000FFFFL.U(32.W))
      dut.io.data_out.expect(1.U(32.W))
    }
  }
}