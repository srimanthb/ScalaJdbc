package Assignments.caseClass

case class DirectorCase( firstname:String, lastname:String, yearOfBirth:Int) {
  def name(): String = {
    s"$firstname $lastname"
  }
}
case class FilmCase( name:String, yearOfRelease:Int, imdbRating:Double, director:DirectorCase) {
  def directorsAge(): Int = {
    director.yearOfBirth
  }

  def isDirectedBy(director: DirectorCase) = {
    this.director == director
  }
}
object DirectorCaseEx extends App {
  val eastwood =  DirectorCase("Clint", "Eastwood", 1930)
  val mcTiernan =  DirectorCase("John", "McTiernan", 1951)
  val nolan =  DirectorCase("Christopher", "Nolan", 1970)


  val inception =  FilmCase("Inception", 2010, 8.8, nolan)
  val highPlainsDrifter =  FilmCase("High Plains Drifter", 1973, 7.7, eastwood)
  println(eastwood)
  println(inception)
}

