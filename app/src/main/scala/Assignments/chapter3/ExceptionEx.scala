package Assignments.chapter3

object ExceptionEx extends App {
  def a=throw new Exception("Errorsss")
  def bar = if(false) " Normal" else a
//  def baz = if(false) "works" else  null
//  println(baz)
  println(a)
}

object A {
  val a=10
  def add:Int={
    a*10
  }
}