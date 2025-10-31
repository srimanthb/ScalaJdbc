package org.sequence

object MethodsEx extends App {
  val a = Seq(1,2,3,4,5)
  val b = Seq(6,7,8)
  val c = 1::2::3::Nil
  println(a.find(_==3))
  println(a.find(_>3))
  println(a.filter(_<3))
  println(a.sortWith(_<_))
  println(a.+:(6))
  println(a++b)
  println(c)
  println(c.map(_*2))


}
