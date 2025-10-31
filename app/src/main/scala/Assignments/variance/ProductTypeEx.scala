package Assignments.variance

case class Name(name:String)
case class Age(age:Int)
case class Person(name:Name,age:Age)

object ProductTypeEx extends App {
  val n = Name("Srimanth")
  val a = Age(21)

  val p = Person(n,a)
  println(s"Hello I am ${p.name.name} and my age is ${p.age.age}")
}
