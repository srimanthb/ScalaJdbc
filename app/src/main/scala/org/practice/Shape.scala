package org.practice

sealed trait Shape
case class Circle(radius :Int) extends Shape
case class Rectangle(l:Int,b:Int) extends Shape
object ShapeMain extends App{
  def area(shape:Shape):Double = shape match{
    case Circle(r) => Math.PI*r*r
    case Rectangle(l,b) => l*b
  }
  println(area(Circle(20)))
}
