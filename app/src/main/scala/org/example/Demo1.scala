package org.example

class Demo1 {
  def display(name :String): String = {
    s"hello $name"
}
}
object Demo1Main extends App{
  val v = new Demo1()
  println(v.display("Srimanth"))
}
