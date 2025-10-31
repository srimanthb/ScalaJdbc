package org.example

object ObjFuncEx {
  def apply(n: Int) : Int = n*n
}
object ObjMain extends App{
  println(ObjFuncEx(5))
  val s = List(2,3,4,5)
  println(s.map(x=>x*2))
  println(s.map(x=>List(x,x*2)))

  println(s.flatMap(x=>List(x,x*2)))

  //  println(s.flatMap(x=>x*2))
}