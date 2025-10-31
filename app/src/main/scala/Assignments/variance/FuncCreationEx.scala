package Assignments.variance

object FuncCreationEx extends App {
  val mul : Function2[Int,Int,Int] = new Function2[Int,Int,Int] {
    override def apply(v1: Int, v2: Int): Int = v1*v2
  }
  println(mul(2,3))

  val add : Function2[Int,Int,Int] = (v1: Int, v2: Int) => v1+v2
  println(add(2,3))

  val sub: (Int,Int) => Int = (x,y) => x-y
  println(sub(5,3))
}
