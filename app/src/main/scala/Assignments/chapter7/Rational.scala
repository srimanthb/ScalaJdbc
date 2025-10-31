package Assignments.chapter7

case class Rational(numerator : Int,denominator : Int) {
  def rational(n:Int,d:Int) : Double = n/d
  rational(numerator,denominator)

}
object Rational {
  implicit val ordering: Ordering[Rational] = Ordering.fromLessThan[Rational]((x, y) =>
    (x.numerator.toDouble / x.denominator.toDouble) <
      (y.numerator.toDouble / y.denominator.toDouble)
  )
//  println(Rational(List(Rational(1, 2), Rational(3, 4), Rational(1, 3)).sorted(ordering)))
}

object RationalMain extends App{
  val order = Ordering.fromLessThan[Rational]((x, y) =>
    (x.numerator.toDouble / x.denominator.toDouble) <
      (y.numerator.toDouble / y.denominator.toDouble))



  println((List(Rational(1, 2), Rational(3, 4), Rational(1, 3)).sorted(order)))
}