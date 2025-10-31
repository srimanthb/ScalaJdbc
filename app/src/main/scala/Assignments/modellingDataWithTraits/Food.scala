package Assignments.modellingDataWithTraits

trait Feline {
  def colour: String
  def sound: String
  def food:Food
}

case class Cat(colour: String, food: Food) extends Feline {
  def sound = "Meow"

}

case class Tiger(colour: String) extends Feline {
  def sound = "Roar"
  def food = TigerFood
}

case class Lion(colour: String, maneSize: Int) extends Feline {
  def sound = "Roar"
  def food = Antelope
}

case class Panther(colour: String) extends Feline {
  def sound = "Roar"
  def food = Licorice
}

sealed trait Food
case object Antelope extends Food
case object TigerFood extends Food
case object Licorice extends Food
case class Catfood(food:String) extends Food

object FelineMain extends App{
  val cat = Catfood("Milk")
  val c = Cat("Black",cat)
  println(c.food)
  println(cat.food)
}