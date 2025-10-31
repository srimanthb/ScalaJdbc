package Assignments.chapter4Traits

trait Feline {
  def colour: String

  def sound: String
}

case class Cat(colour: String, food: String) extends Feline {
  def sound = "Meow"
}

case class Tiger(colour: String) extends Feline {
  def sound = "Roar"
}

case class Lion(colour: String, maneSize: Int) extends Feline {
  def sound = "Roar"
}

case class Dog(colour: String) extends Feline {
  def sound = "Bow"
}

case class Panther(colour: String) extends Feline {
  def sound = "Roar"
}

object FelineMain extends App {
  val cat = Cat("White", "Milk")
  val tiger = Tiger("Orange")
  val lion = Lion("Orange", 100)
  val dog = Dog("Black")
  val panther = Panther("Black")
  println(s"${cat.colour} and ${cat.food} and ${cat.sound}")
  println(s"${tiger.colour} and ${tiger.sound}")
  println(s"${lion.colour} and ${lion.maneSize} and ${lion.sound}")
  println(s"${panther.colour} and ${panther.sound}")
  println(s"${dog.colour} and ${dog.sound}")

}
