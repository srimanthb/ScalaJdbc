package Assignments.caseClass

case class Cat1(colour:String,food:String)

object CatPMEx extends App {
  def willserve(cat:Cat1):Boolean = cat match{
    case Cat1(_,"Chips") => true
    case Cat1(_,_) => false
  }
  val c = Cat1("Black","hips")
  println(willserve(c))
}
