package AssignmentOf4Weeks

class Game {
  def play(): String = "Playing a generic game"
}

class Football extends Game {
  override def play(): String = "Playing Football"
}

class Cricket1 extends Game {
  override def play(): String = "Playing Cricket"
}
class GameBox[A] {
  def getObject(a : A) : A = a
}
class GameBox2[+A](val game: A) {
  def getObject[AA >: A](a : AA) : AA = a

}
class Trainer[-B] {
  def getObject[BB <: B](a : BB) : BB = a

}

object ContraAndCoVariance extends App {
//  val footballBox = new GameBox[Game](new Football)
//  println(footballBox.play)
val footballBox2 = new GameBox2[Game](new Football)
  val fbBox: Game = footballBox2.game
  println(fbBox.play())

  val trainer = new Trainer[Game]
  val cricketTrainer:Trainer[Cricket1] = trainer
  println(cricketTrainer.getClass.getSimpleName)
  val a = new GameBox[Game].getObject(new Football)
  println(a.play())
}
