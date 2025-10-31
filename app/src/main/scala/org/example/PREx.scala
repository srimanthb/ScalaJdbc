package org.example

object PREx extends App{
  val x:Int = 10
  x match{
    case 1 => println("One")
    case 2=> println("two")
    case something => println(s"Other $something")
  }
  def value(value : Any):String = value match{
    case i :Int => s"Integer ${i}"
    case s:String => s"String $s"
    case _ => "Other"
  }
  println(value(10))
  println(value("Sri"))
}
