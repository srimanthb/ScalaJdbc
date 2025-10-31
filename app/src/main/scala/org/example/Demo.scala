package org.example

class Demo {
  def greet(): Unit = {
    println("Good Morning")
  }
}
object DemoMain  {
  def main(args: Array[String]): Unit = {
    println("Main method started")
    val a = new Demo()
//    a.greet()
    var x:Option[String] = None
//    x=Some("Srimanth")
//    println(x.getOrElse("Nothing mentioned"))


  }
}
