package Assignments.modellingDataWithTraits

sealed trait Calculator
case class Success(result:Int) extends Calculator
case class Failure(reason:String) extends Calculator

object Calculator {
  def +(calc:Calculator,operand:Int) = calc match{
    case Success(result) => result + operand
    case Failure(reason) => reason
  }
  def -(calc:Calculator,operand:Int) = calc match{
    case Success(result) => result - operand
    case Failure(reason) => reason
  }
  def /(calc:Calculator,divisor:Int) = calc match{
    case Success(result) => divisor match{
      case 0 => "Can't divide by zero"
      case _ => Success(result/divisor)
    }
    case Failure(reason) => reason
  }
}
object CalcMain extends App{
  println(Calculator.+(Success(1),1))
  println(Calculator.-(Failure("Its A String"),1))
  println(Calculator./(Success(12),6))
  println(Calculator./(Success(3),0))
  println(Calculator./(Failure("Hello"),10))

}

