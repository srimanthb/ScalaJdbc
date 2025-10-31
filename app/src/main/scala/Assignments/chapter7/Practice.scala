package Assignments.chapter7

trait Game[A] {
  def name(gameName : A):String
}

object Cricket extends Game[Persons]{
  override def name(player: Persons ): String = s"Its ${getClass.getSimpleName} played by ${player.player}"
}



case class Persons(player : String)
object Practice extends App{
  def playing[A](x : A)(implicit y : Game[A]) = {
    y.name(x)
  }

  implicit val gamename : Game[Persons] = Cricket
  val a = Persons("Srimanth")
  println(playing(a))

}
