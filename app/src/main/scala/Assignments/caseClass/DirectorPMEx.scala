package Assignments.caseClass

object DirectorPMEx extends App {
  def critic(director: DirectorCase):Double = director match{
    case DirectorCase("Clint", "Eastwood",_)  => 10.0
    case DirectorCase("John", "McTiernan", _) => 7.0
    case _ => 3.0
  }
  val eastwood =  DirectorCase("Clint", "Eastwood", 1930)
  val mcTiernan =  DirectorCase("John", "McTiernan", 1951)
  val nolan =  DirectorCase("Christopher", "Nolan", 1970)
  println(critic(eastwood))
  println(critic(mcTiernan))
  println(critic(nolan))
}
