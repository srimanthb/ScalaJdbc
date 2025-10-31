package AssignmentOf4Weeks

object FunctionTypes extends App {
  println("Named function" )
  def double(x:Int): Int = x*2
  println(double(7))


  println("Anonymous Function")
  val add = (x:Int,y:Int) => x+y
  println(add(2,4))

  println("Higher order function")
  def operation(f:(Int,Int) => Int, x:Int, y: Int) = {
    f(x,y)
  }
  val multiply = operation((a,b) => a*b , 5,9)
  println(multiply)

  println("Nested Function")
  def outer(x:Int):Int = {
    def inner(y:Int):Int = {
      y*2
    }
    inner(x)+10
  }
  println(outer(4))

  println("recursive function")
  def factorail(x:Int):Int = {
    if(x == 0) 1 else x*factorail(x-1)
  }
  println(factorail(5))


  println("Partial Function")
  def adding(x:Int,y:Int,z:Int):Int = x + y + z
  val sum = adding(2,_:Int,_:Int)
  println(sum(3,4))

  val divide: PartialFunction[Int, Int] = {
    case x if x != 0 => 10 / x
  }

  println(divide.isDefinedAt(2))

  println("Curried function")
  def sub(a:Int)(b:Int) = {
    a-b
  }
  val subtraction = sub(5)_
  println(subtraction(3))

}
