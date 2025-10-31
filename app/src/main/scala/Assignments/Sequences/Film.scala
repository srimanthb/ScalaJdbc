package Assignments.Sequences

case class Film(name: String,yearOfRelease: Int,imdbRating: Double)
case class Director(firstName: String,lastName: String,yearOfBirth: Int,films: Seq[Film])
object FilmMain extends App {
  val memento =  Film("Memento", 2000, 8.5)
  val darkKnight =  Film("Dark Knight", 2008, 9.0)
  val inception = Film("Inception", 2010, 8.8)
  val highPlainsDrifter = Film("High Plains Drifter", 1973, 7.7)
  val outlawJoseyWales = Film("The Outlaw Josey Wales", 1976, 7.9)
  val unforgiven = Film("Unforgiven", 1992, 8.3)
  val granTorino = Film("Gran Torino", 2008, 8.2)
  val invictus = Film("Invictus", 2009, 7.4)
  val predator = Film("Predator", 1987, 7.9)
  val dieHard = Film("Die Hard", 1988, 8.3)
  val huntForRedOctober = Film("The Hunt for Red October", 1990, 7.6)
  val thomasCrownAffair = Film("The Thomas Crown Affair", 1999, 6.8)
  val eastwood = Director("Clint", "Eastwood", 1930,
    Seq(highPlainsDrifter, outlawJoseyWales, unforgiven, granTorino, invictus))
  val mcTiernan = Director("John", "McTiernan", 1951,
    Seq(predator, dieHard, huntForRedOctober, thomasCrownAffair))
  val nolan = Director("Christopher", "Nolan", 1970,
    Seq(memento, darkKnight, inception))
  val someGuy =  Director("Just", "Some Guy", 1990,
    Seq())
  val directors = Seq(eastwood, mcTiernan, nolan, someGuy)

  def filmsCount(noOfFilms:Int):Seq[Director] =
    directors.filter(x => x.films.length > noOfFilms)
  println(filmsCount(0).mkString(","))
  println("------------------------------------")

  println(directors.map(_.yearOfBirth))
  println("------------------------------------")

  def isOlder(year:Int):Seq[Director] = {
    directors.filter(_.yearOfBirth<year)
  }
  println(isOlder(1940))
  println("------------------------------------")

  def olderAndNoOfFilms(year:Int,noOfFilms:Int):Seq[Director] = {
    directors.filter(x => x.yearOfBirth<year && x.films.length>noOfFilms)
  }
  println(olderAndNoOfFilms(1955,2).mkString("(,)"))
  println("------------------------------------")

  def sorting(ascending:Boolean = true):Seq[Director] = {
    if(ascending) directors.sortWith((a,b) => a.yearOfBirth<b.yearOfBirth)
    else directors.sortWith((a,b) => b.yearOfBirth<a.yearOfBirth)
  }
  println("------------------------------------")

  println(sorting())
  println(sorting(false))
  println("------------------------------------")

  println("Nolan FIlms")
  val w = nolan.films.map(_.name)
  println(w)
  println("------------------------------------")

  println("All directors films")
  val f = directors.map(_.films)
  println(f)
  println("------------------------------------")

  println(s"mcTiernan earliest films order")
  def earliestFilm():Seq[Film] = {
    mcTiernan.films.sortWith((a,b)=>a.yearOfRelease>b.yearOfRelease)
  }
  println(earliestFilm())
  println("------------------------------------")

  println("All films sorting based on IMDB")
  def sortImdb():Seq[Seq[Film]] = {
    directors.map(_.films.sortWith((a,b)=> a.imdbRating>b.imdbRating))
  }
  println(sortImdb())
  println("------------------------------------")
  println("Average score")
  val avg = directors.flatMap(_.films)
  val average = avg.foldLeft(0.0)((a,b)=>a+b.imdbRating)/avg.length
  println(average)


  println("------------------------------------")
  val names = directors.flatMap(_.films.map(_.name))
  for(i <- names){
    println(s"Tonight only! $i by DIRECTOR!")
  }

  println("-------------------")
  directors.foreach(d=>d.films.foreach(f=> println(s"Tonight only! ${f.name} by ${d.firstName} ${d.lastName} !")))

  println("------------------------------")
  val d = directors.flatMap(_.films)
  val earliest = d.minBy(_.yearOfRelease)
  println(earliest)
}

// https://mvnrepository.com/artifact/org.mockito/mockito-core
//testImplementation("org.mockito:mockito-core:4.8.1")
// https://mvnrepository.com/artifact/org.mockito/mockito-scala-scalatest
//testImplementation("org.mockito:mockito-scala-scalatest_2.13:1.17.30")