package org.practice

abstract class Animalss {
  def name:String
}
abstract class Pet extends Animalss{}

class Catss extends Pet{
  override def name = "Its a Cat"
}
class Dog extends Pet{
  override def name: String = "Its a Dog"
}
class Horse extends Animalss{
  override def name: String = "Its a horse"
}
class Petcontainer[P <: Pet](p:P) {
  def pet:P = p
}
object BoundsEx extends App {
   val dogContainer = new Petcontainer[Dog](new Dog)
   val catContainer = new Petcontainer[Catss](new Catss)
//   val horseContainer = new Petcontainer[Horse](new Horse)
  println(dogContainer)
  println(catContainer)
}
