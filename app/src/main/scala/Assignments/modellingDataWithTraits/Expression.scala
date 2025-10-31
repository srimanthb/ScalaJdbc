package Assignments.modellingDataWithTraits

sealed trait Expression {
  def eval: Double = this match {
    case Addition(l, r) => l.eval + r.eval
    case Subtraction(l, r) => l.eval - r.eval
    case Number(n) => n
  }
}

case class Addition(left: Expression, right: Expression) extends Expression

case class Subtraction(left: Expression, right: Expression) extends Expression

case class Number(number: Double) extends Expression

object ExpressionMain extends App {
  val a = Addition(Number(1), Addition(Number(2), Addition(Number(3), Number(4))))
  val b = Subtraction(Number(1), Addition(Number(2), Addition(Number(3), Number(4))))

  println(a.eval)
  println(b.eval)
}