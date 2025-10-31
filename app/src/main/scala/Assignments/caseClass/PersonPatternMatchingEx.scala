package Assignments.caseClass

case class Person1(fname:String,lname:String)

object PersonPatternMatchingEx extends App {
  def inspect(person:Person1) :String = person match{
    case Person1("Sai","Srimanth") => "Hey its me!"
    case _ => "Its not me "
  }
  val p = Person1("Sai","Srimanth")
  println(inspect(p))
}
