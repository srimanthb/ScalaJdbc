package Assignments.chapter3

class Cat(val name:String,val colour :String,val food:String) {}
object CatMain extends App{
  val oswald = new Cat("Oswald","black","Milk")
  val henderson = new Cat("Henderson","Ginger","Chips")
  val quentin = new Cat("Quentin","Tabby and white","Curry")
  println(s"${oswald.name} is ${oswald.colour} colour and eats ${oswald.food}" )
  println(s"${henderson.name} is ${henderson.colour} colour and eats ${henderson.food}")
  println(s"${quentin.name} is ${quentin.colour} colour and eats ${quentin.food}")
}
