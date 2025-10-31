package Assignments.chapter7

final case class Order(units: Int, unitPrice: Double) {
  val totalPrice: Double = units * unitPrice
}

object OrderTotalPrice {
  implicit val ordertp = Ordering.fromLessThan[Order]((a,b) => a.totalPrice > b.totalPrice)
}

object OrderNoOfUnits {
  implicit val orderUnits = Ordering.fromLessThan[Order]((a,b) => a.units > b.units)
}
object OrderPrice {
  implicit val orderPrice = Ordering.fromLessThan[Order]((a,b) => a.unitPrice > b.unitPrice)
}


object OrderingOrders extends App{
//  import OrderNoOfUnits._
  import OrderTotalPrice._
  val a = List(Order(2,3.0),Order(5,4.0),Order(1,2.0)).sorted
  println(a)



}
