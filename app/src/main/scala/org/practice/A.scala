package org.practice

trait A {
  def hello(): Unit = println("hello from A")
}
trait F {
  def hello(): Unit = println("HELLO FROM F")
}
trait B extends F {
  override def hello(): Unit = {
    super.hello()
    println("Hello from B")
  }
}
trait C extends A{
  override def hello(): Unit = {
    super.hello()
    println("Hello from C")
  }
}
class D extends B with C {
  override def hello(): Unit = {
    super.hello()
    println("HELLO FROM d")
  }
}
object E extends App{
  new D().hello()
}