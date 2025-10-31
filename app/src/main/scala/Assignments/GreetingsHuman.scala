package Assignments

import scala.runtime.Nothing$

object Person {
  val firstname = "Sai"
  val lastname = "Srimanth"
}
object Alien {
  def greet(p: Person.type): String = {
    "Good morning"+" "+ p.firstname+" "+p.lastname
  }
}
object GreetingsHuman extends App {
  println(Alien.greet(Person))

}
