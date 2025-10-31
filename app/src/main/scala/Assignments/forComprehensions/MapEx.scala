package Assignments.forComprehensions

object MapEx extends App{
  val x = Map("a" -> 1,"b" -> 2,"c" -> 3)
  x + ("d" -> 4)
  println(x)

  var y = Map("a" -> 1,"b" -> 2,"c" -> 3)
  y += ("d" -> 4)
  println(y)

  val a = scala.collection.mutable.Map("f"-> 6)+("h" -> 1,"b" -> 2,"c" -> 3)+("e"->5)
  a += ("d" -> 4)
  println(a)

//  val example = List("a = 1"," b = 2", "c = 3")
//  val res = example.flatMap{
//    case (str,num) => (1 to 3).map(x => (str + x) -> (x * num))
//  }

}

