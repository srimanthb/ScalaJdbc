package Assignments.variance

object FunctionCreationEx extends App {
  val add = (a: Int, b: Int) => a + b
  println(add(4, 5))

  val sayHi = () => "Hi"
  println(sayHi)

  def sum(a: Int, b: Int): Int = a + b

  val sum: Int = sum(3, 4)
  println(sum)


  val multiply: (Int, Int) => Int = new Function2[Int, Int, Int] {
    override def apply(v1: Int, v2: Int): Int = v1 * v2

    println(multiply(5, 10))
  }
}