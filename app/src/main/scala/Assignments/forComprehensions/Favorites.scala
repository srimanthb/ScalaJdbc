package Assignments.forComprehensions

object Favorites extends App{
  val people = Set(
    "Alice",
    "Bob",
    "Charlie",
    "Derek",
    "Edith",
    "Fred")
  val ages = Map(
    "Alice" -> 20,
    "Bob" -> 30,
    "Charlie" -> 50,
    "Derek" -> 40,
    "Edith" -> 10,
    "Fred" -> 60)
  val favoriteColors = Map(
    "Bob" -> "green",
    "Derek" -> "magenta",
    "Fred" -> "yellow")
  val favoriteLolcats = Map(
    "Alice" -> "Long Cat",
    "Charlie" -> "Ceiling Cat",
    "Edith" -> "Cloud Cat")

  def favoriteColor(p: String): Option[String] = favoriteColors.get(p)
  println(favoriteColor("Bob"))

  def favoriteColor2(p:String): String = favoriteColors.getOrElse(p,"beige ")
  println(favoriteColor2("Bob"))
  println(favoriteColor2("Bobby"))

  def printColor: Set[Option[String]] = people.map(x => favoriteColors.get(x))
  println(printColor)

  def printColor1 = people.foreach(x=>println(favoriteColors.get(x)))
  printColor1

  println("---------------------")
  def lookup[A](n:String,p:Map[String,A]):A = p(n)
  println(lookup("Bob",favoriteColors))

  println("----------------------")

  def oldest =  ages.values.toList
  println(oldest.sortWith((a,b) => a<b))
}
