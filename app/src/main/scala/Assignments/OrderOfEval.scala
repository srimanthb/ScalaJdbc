package Assignments
object argh {
  def a = {
    println("a")    //abacaba
    1
  }
  val b = {
    println("b")
    a+2
  }
  def c = {   //cababaa
    println("c")
    a
    b + "c"
  }
}
object OrderOfEval extends App {

  argh.c+argh.b+argh.a

}
