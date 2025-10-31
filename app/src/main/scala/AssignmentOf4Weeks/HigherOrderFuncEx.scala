package AssignmentOf4Weeks

object HigherOrderFuncEx extends App {
  def add(n: Int): Int = n * 2

  def adding(f: Int => Int, x: Int): Int = f(f(f(f(x))))

  println(adding(add, 6))

  def multiplier(x: Int): Int => Int = {
    (y: Int) => y * x
  }

  val double = multiplier(2)
  println(double(123))

  val a = List(1,2,3,4,5)
  def operating(l:List[Int], operation:Int => Int): List[Int] = {
    l.map(operation)
  }
  private val squares = operating(a, x => x*x)
  private val increment = operating(a,_+1)

  println(squares)
  println(increment)
}
