package Assignments.chapter3


case class Cats(colour:String,food:String)
object CatCaseClass extends App{
  val c = Cats("Black","chips")
  println(c)
}
