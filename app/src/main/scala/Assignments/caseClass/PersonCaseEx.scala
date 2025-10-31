package Assignments.caseClass

case class PersonCase(name:String) {
  def greet:String = name
}
object PersonCase {
  def apply(name:String) = {
   new PersonCase("qwerty asdfg")
  }
}
object PersonCaseEx extends App {
  val p = PersonCase("abc")
  println(p.greet)

}