package Assignments.chapter3

object ValvsLazyVal extends App {
  val x = {
    println("Its x")
    10
  }
  lazy val y = {
    println("its y")
    20
  }
  println(x)
//  println(y)
}
