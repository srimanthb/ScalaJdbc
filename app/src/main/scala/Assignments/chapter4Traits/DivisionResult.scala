package Assignments.chapter4Traits

sealed trait DivisionResult
case class Finite(value:Int) extends DivisionResult
case class Infinity() extends DivisionResult

object divide {
  def apply(a:Int,b:Int):DivisionResult = {
    if(b==0) Infinity() else Finite(a/b)
  }
}
object DivideMain extends App {
  val result = divide(1, 2) match {
    case Finite(value) => s"Finite value - ${value} "
    case Infinity() => s"Its infinite"
  }
  println(result)
}