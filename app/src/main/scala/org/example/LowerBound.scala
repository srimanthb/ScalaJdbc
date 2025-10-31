package org.example


class Animal {
  def sound():String = "Animal sounds"
}

class Dog extends Animal{
  override def sound(): String = "Dog barks"
}
class Husky extends Dog{
  override def sound(): String = "its husky"
}
class Cat extends Animal{
  override def sound(): String = "Cat meows"
}

class ABCD[Dog <: Animal](val a:Animal) {
  def makeSound():String = a.sound()
}

class XYZ[Dog >: Husky](val a : Husky) {
  def mkSound():String = a.sound()
}

class UB[T >: Dog](val a : Animal) {
  def makesound():String = a.sound()
}

class LB[T <: Dog](val a : T) {
  def makeSound() : String = a.sound()
}
object LowerBound extends App{
  val dogUB = new UB(new Animal)
  val dogLB = new LB(new Husky)
  println(dogUB.makesound())
  println(dogLB.makeSound())
  val d = new ABCD(new Dog)
  println(d.makeSound())

  val e = new XYZ(new Husky)
  println(e.mkSound())


}
