import chisel3._
import chisel3.util._
import _root_.circt.stage.ChiselStage
import java.nio.file.{Files, Paths}
import java.nio.charset.StandardCharsets

class Hello extends Module {
  var io = IO(new Bundle {
    var in_a = Input(UInt(3.W))
    var in_b = Input(UInt(3.W))
    var out  = Output(UInt(6.W))
  })

  io.out := io.in_a + io.in_b
}

class Multiply extends Module {
  var io = IO(new Bundle {
    var in_a = Input(UInt(3.W))
    var in_b = Input(UInt(3.W))
    var out  = Output(UInt(6.W))
  })

  io.out := io.in_a * io.in_b
}


object GenHello extends App {
  val sv = ChiselStage.emitSystemVerilog(
    gen = new Multiply(),
    firtoolOpts = Array(
      "-disable-layers=Verification",
      "-disable-layers=Verification.Assert",
      "-disable-layers=Verification.Assume",
      "-disable-layers=Verification.Cover",
  "-strip-debug-info"
    )
  )
  Files.write(Paths.get("/Users/austonlu/Workspace/ChiselWorkSpace/helloword_copy/hello_github/gen/multiply.sv"), sv.getBytes(StandardCharsets.UTF_8))
}
