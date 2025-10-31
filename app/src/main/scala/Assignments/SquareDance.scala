package Assignments

class Square {
  def square( a:Int):Double = a*a
}
class Cube {
  def cube(a:Int) :Double =a*a*a
}

object SquareDance extends App {
  val sq = new Square
  val cube = new Cube
    println(sq.square(5))
    println(cube.cube(5))
}