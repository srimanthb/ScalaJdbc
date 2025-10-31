package Assignments.variance

class SumTypeEx{}
sealed trait Shape {
  def draw(): String = "Drawing a shape"
}

case class Circle() extends Shape {
  override def draw() = "Drawing a circle"
}

case class Square() extends Shape {
  override def draw() = "Drawing a square"
}

object ShapeExample extends App {
  val s1 =  Circle()
  val s2 =  Square()

  println(s1.draw())
  println(s2.draw())
}