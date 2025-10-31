package Assignments.forComprehensions

class Calculation {
  def calculator(operand1: String, operator: String, operand2: String): Unit = {
     val a = for{
       b <- Some(operand1.toInt)
       c <- Some(operand2.toInt)
       d = operator match{
         case "+" => b + c
         case "-" => b - c
         case "*" => b * c
         case "/" => b / c
       }
     } yield d
    println(a)
  }
}
object CalculationMain extends App{
  val c = new Calculation
  c.calculator("3","+","5")

}