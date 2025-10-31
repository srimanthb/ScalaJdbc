package Assignments.forComprehensions

object RandomWords extends App {
  val subjects = List("Noel", "The cat", "The dog")
  val verbs  = List("wrote", "chased", "slept on")
  val objects = List("the book", "the ball", "the bed")

  def randomWords : List[(String,String,String)] = {
    for{
      s <- subjects
      v <- verbs
      o <- objects
    } yield (s,v,o)
  }
  def nested  = {
    for(s <- subjects ; v <- verbs ; o <- objects) println(List(s + " " +  v + " " +o))
  }

  println(randomWords)
  println(nested)
}
