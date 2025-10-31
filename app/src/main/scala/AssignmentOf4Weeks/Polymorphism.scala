package AssignmentOf4Weeks

sealed trait Games {
  def noOfPlayers:Int
}

case object Cricket extends Games{
  override def noOfPlayers: Int = 11
}
case object Kabaddi extends Games{
  override def noOfPlayers: Int = 7
}
case object Volleyball extends Games{
  override def noOfPlayers: Int = 6
}

object Polymorphism  extends App {
  def matching(game: Games): Int = game match {
    case Cricket => Cricket.noOfPlayers
    case Kabaddi => Kabaddi.noOfPlayers
    case Volleyball => Volleyball.noOfPlayers
  }
  println(matching(Cricket))
}
