package AssignmentOf4Weeks

class Calculator {
  def calculator[A](x:A,operation:String,y:A):Any = operation match {
    case "+" => (x,y) match {
      case (x:Int,y:Int) => x+y
      case (x:Double,y:Double) => x+y
    }
    case "-" => (x,y) match {
      case (x:Int,y:Int) => x-y
      case (x:Double,y:Double) => x-y
    }
    case "*" =>(x,y) match {
      case (x:Int,y:Int) => x*y
      case (x:Double,y:Double) => x*y
    }
    case "/" => (x,y) match {
      case (x:Int,y:Int) => x/y
      case (x:Double,y:Double) => x/y
    }
  }


}
object Demo extends App{
  println(new Calculator().calculator(10,"+",20))
  println(new Calculator().calculator(10.3,"*",20.5))
}
