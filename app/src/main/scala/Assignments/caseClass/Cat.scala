package Assignments.caseClass

case class Cat(name:String,colour:String,food:String)
object CatMain extends App{
  val oswald =  Cat("Oswald","black","Milk")
  val quentin = Cat("Quentin","Tabby and white","Curry")
  val henderson = Cat("Henderson","Ginger","Chips")
  println(oswald)
  println(henderson)
  println(quentin)
}



