package TestingClasses

trait Payment {
   def payment(amount : Double) : Boolean
}
class PaymentService(typeOfPayment : Payment){
  def pay(amount : Double) : String = {
    if(typeOfPayment.payment(amount)) "Payment Successfull"
    else " Payment Failed "
  }
}
