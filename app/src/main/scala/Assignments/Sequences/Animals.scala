package Assignments.Sequences

object Animals extends App{
  val animals = Seq("cat","dog","penguin")
  println(animals :+ "tyrannosaurus")
  println("mouse" +: animals)
  println(2 +: animals)
}
