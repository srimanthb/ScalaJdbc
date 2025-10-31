package org.practice

sealed trait Example4
final case object End extends Example4
final case class Cons(head:Int, tail:Example4) extends Example4
object Ex4Main extends App{
  val a:Example4 = Cons(1,Cons(2,Cons(3,End)))
  def show(lst: Example4): String = lst match {
    case End => "End"
    case Cons(h, t) => s"$h -> " + show(t)
  }

  println(show(a))
}