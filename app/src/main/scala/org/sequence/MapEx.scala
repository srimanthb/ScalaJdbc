package org.sequence

object MapEx extends App{
  val a = Map("Hai" -> "1","Hello" -> "2")
  val b = a.map{
    case(c,d) => (c.toUpperCase(),d.toUpperCase())
  }
  println(b)
  val s = Seq(1,2,3)
  println(s.headOption)
  println(s.mkString(","))
  println(s.mkString("[",",","]"))

  val c = List(List("hello"),List("Hello"))
  val d = c.map(_.map(_.toUpperCase))
  val e = c.flatMap(_.flatMap(_.toUpperCase()))
  println(d)
  println(e)


}
