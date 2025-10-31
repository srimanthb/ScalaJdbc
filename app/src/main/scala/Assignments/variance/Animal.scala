
package Assignments.variance

trait Animal {
def name:String
}
case class Cat(name:String) extends Animal
case class Dog(name:String) extends Animal
class Cage[+A](val animal :A) {
  def get:A = animal
}
class Trainer[-A] {
  def train(animal:A) :String = s"Training a ${animal}"
}
class Box[A](val value:A)
object AnimalMain extends App{
  val dogCage : Cage[Dog] = new Cage(Dog("Puppy"))
  val catCage : Cage[Cat] = new Cage(Cat("Kitty"))
  val animalCage : Cage[Animal] = dogCage
  val catAnimalCage : Cage[Animal] = catCage
  println(animalCage.get)
  println(catAnimalCage.get)

  val animalTrainer : Trainer[Animal] = new Trainer[Animal]
  val dogTrainer: Trainer[Dog] = animalTrainer
  println(dogTrainer.train(Dog("John")))
//  val dogBox: Box[Dog] = new Box(Dog("Tommy"))
//  val animalBox:Box[Animal] = dogBox
//  println(animalBox.value)

  val sum = (a:Int,b:Int) => (a+b)
  println(sum(1,2))
}
