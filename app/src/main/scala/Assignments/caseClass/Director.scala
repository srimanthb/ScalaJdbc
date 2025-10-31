package Assignments.caseClass

case class Director(firstname:String,lastname:String,yearOfBirth:Int) {
  def name = s"$firstname $lastname"
}

case class Film(name:String,yearOfRelease:Int,imdbRating:Double,director:Director) {
  def highestRating(f1:Film,f2:Film):String = {
    if(f1.imdbRating>f2.imdbRating)f1.name else f2.name
  }
}
object DirectorMain extends App{
  val eastwood =  Director("Clint", "Eastwood", 1930)
  val mcTiernan =  Director("John", "McTiernan", 1951)
  val nolan =  Director("Christopher", "Nolan", 1970)
  val someBody =  Director("Just", "Some Body", 1990)
  val memento =  Film("Memento", 2000, 8.5, nolan)
  val darkKnight =  Film("Dark Knight", 2008, 9.0, nolan)
  val inception =  Film("Inception", 2010, 8.8, nolan)
  println(eastwood)
  println(memento.highestRating(darkKnight,inception) + " has more imdb")
  println(someBody.name)
}
