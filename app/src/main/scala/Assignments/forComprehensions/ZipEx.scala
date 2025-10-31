package Assignments.forComprehensions

object ZipEx extends App{
  val a = Seq(1,2,3,4)
  val b = Seq(5,6,7,8)
  val c = a.zip(b)
  println(a.zip(b))
  println(a.zipWithIndex)
//  println(a.zipAll(b))
  println(a.lazyZip(b))
  println(c.unzip)

  val (p,l) = (1,2)
  println(p)

  val m = Map("a" -> 1,"b" -> 2,"c" -> 3)
    println(m)
  println(m("a"))
  println(m.get("b"))
//  println(m("d"))      ---------> No such element exception
  println(m.get("d"))
  println(m.getOrElse("d",4))



}
