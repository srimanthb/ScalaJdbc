package AssignmentOf4Weeks

import scala.collection.mutable

object StackEx extends App{
  val s = mutable.Stack(1,2)
  println(s)
  println( s.append(3))
  println(s.take(6))
  println(s)
  println("----------------")
  s.push(10)
  s.push(20)
  s.push(30)
  println(s)
  s.pop()
  println(s)
  s.push(40,50,60)
  println(s)

}
