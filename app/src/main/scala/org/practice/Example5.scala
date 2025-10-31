package org.practice

sealed trait Example5 {
 def length:Int
}
class Box[A](value:A) {
  def get:A = value
  def identity[A](x:A):A = x
}
object BoxMain extends App{
  val a = new Box[Int](7)
  val b = new Box[String]("Hellooo")
  println(a.get)
  println(b.get)
  println(a.identity(1))
  def swap[A,B](pair:(A,B)):(B,A)=(pair._2,pair._1)
  println(swap(1,"scala"))


}


class Box1[+A](value :A) {
  def get:A = value
}