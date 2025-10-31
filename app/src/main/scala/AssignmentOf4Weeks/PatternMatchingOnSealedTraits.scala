package AssignmentOf4Weeks

sealed trait Payment
case class Cash() extends Payment
case class Upi() extends Payment
case class Card() extends Payment

object PatternMatchingOnSealedTraits extends App{
  val a = new Payment {
    def mode(p:Payment) : String = p match {
      case Cash() => "Payment mode is Cash"
      case Upi() => "Payment mode is UPI"
      case Card() => "Payment mode is Card"
    }
  }
  println(a.mode(Cash()))
}
