package org.example

class ObjLiteralEx {

}
object A extends App {
  val person = new {
    val name = "Srimanth"
    val age = 21
  }
  println(person.name)
  println(person.age)
}
