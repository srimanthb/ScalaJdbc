package Assignments.chapter4Traits

sealed trait Shape {
  def sides():Int
  def perimeter():Double
  def area():Double
}
case class Circle(radius:Double,color: Color) extends Shape {
  override val sides: Int = 1
  override val perimeter: Double = 2 * math.Pi * radius
  override val area: Double = math.Pi * radius* radius
}
case class Rectangle(length:Int,breadth:Int,color: Color) extends Shape{
  override val sides: Int = 4
  override val perimeter: Double = 2 * length + 2* breadth
  override val area: Double = length * breadth
}
case class Square(length:Int,color: Color) extends Shape {
  override val sides: Int = 4
  override val perimeter: Double = 4 * length
  override val area: Double = length * length
}

sealed trait Color {
  def red:Double
  def green:Double
  def blue:Double
  def isLight = (red + green + blue)/3.0 > 0.5
  def isDark = !isLight
}
case object Red extends Color {
  val red = 1.0
  val green = 0.0
  val blue = 0.0
}
case object Yellow extends Color {
  val red = 1.0
  val green = 1.0
  val blue = 0.0
}
case object Pink extends Color {
  val red = 1.0
  val green = 0.0
  val blue = 1.0
}
case class CustomColor(red: Double, green: Double, blue: Double) extends Color

object Draw {
  def apply(shape: Shape): String = shape match {
    case Circle(radius,color) => s"A ${color} circle of radius ${radius} cm"
    case Rectangle(length, breadth,color) => s"A ${color} Rectangle of length ${length} and breadth ${breadth}"
    case Square(length,color) => s"A ${color} square of side ${length}"
  }
  def apply(color:Color):String = color match {
    case Red => "red"
    case Yellow => "yellow"
    case Pink => "Pink"
    case color => if(color.isLight) "Light" else "Dark"
  }
}



object ShapeTrait extends App {
//  val c= Circle(2)
//  println(c.sides)
//  println(c.perimeter)
//  println(c.area)
//  val r = Rectangle(5,10)
//  println(r.sides)
//  println(r.perimeter)
//  println(r.area)
//  val s = Square(4)
//  println(s.sides)
//  println(s.perimeter)
//  println(s.area)

//  println(Draw(Circle(10)))
//  println(Draw(Rectangle(4,5)))
//  println(Draw(Square(9)))

  println(Draw(Circle(10, Pink)))
  println(Draw(Rectangle(3, 4, CustomColor(0.4, 0.4, 0.6))))
  println(Draw(Square(5,Red)))
  println(Draw(CustomColor(1,2,1 )))
}


