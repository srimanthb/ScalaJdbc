package org.practice

sealed trait Animal
case class Dogs(name:String) extends Animal
case class Cat(name:String) extends Animal

object AnimalMain extends App{
  def sound(sounds:Animal): String = sounds match{
    case Dogs(name) => s"$name says : Bow"
    case Cat(name) => s"$name says : meow"
  }
  val a:List[Animal] = List(Dogs("puppy"),Cat("Kitty"))
  a.foreach(a=> println(sound(a)))
}

