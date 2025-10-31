//package org.example
//
//trait TraitEx {
//  def display(name: String): Unit
//}
//abstract class Animal{
//  def sound(): String
//}
//class Dog extends Animal{
//  override def sound(): String = "Bark"
//}
//object Main extends App{
//  val a = new TraitEx {
//    override def display(name: String): Unit = println(s"Hello $name")
//  }
//  a.display("All")
//  val b = new Animal{
//    def sound():String = "Sounds"
//  }
//  println(b.sound())
//  val v= new Dog()
//  println(v.sound())
//}