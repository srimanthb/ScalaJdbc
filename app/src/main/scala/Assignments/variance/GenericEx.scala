package Assignments.variance

//case class GenericEx (v:Int)

class Boxes[A](value:A) {
  def getValue:A = value
  def printElement[T](e:T):String = {
    s"Element : $e"
  }
}
object GenericMain extends App{
  val intBox = new Boxes(10)
  val strBox = new Boxes[String]("Hello from scala")
  println(intBox.getValue.getClass)
  println(strBox.printElement("helloo"))
  println(strBox.getValue)
}

