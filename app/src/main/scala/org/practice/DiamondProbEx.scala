package org.practice

trait One {
  def hello:Unit = println("1")
}
trait Two extends One {
  override def hello:Unit = {
    super.hello
    println("2")
  }
}
trait Three extends One{
  override def hello:Unit =
    println("3")
    super.hello

}
class DiamondProbEx extends Two with Three {
  override def hello: Unit = {
    println("4")
    super.hello
  }
}
object DiamondProbExMain extends App{
  new DiamondProbEx().hello
}