package org.example

case class CaseClassEx(val name:String,val age:Int) {

}
object MainExample extends App{
  val a = new CaseClassEx("Srimanth",21)
  println(a)
  val b = a.copy()
  println(b)
}
