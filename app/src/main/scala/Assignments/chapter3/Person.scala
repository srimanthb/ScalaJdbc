package Assignments.chapter3
class Person {
def greet():String = "Hello"
}
object Person {
  def apply(name:String):String = {
    val parts = name.split(" ")
    parts(0)
  }
}
object PersonMain extends App{
  println(Person("Sai Srimanth B"))
  println(new Person().greet())
}
