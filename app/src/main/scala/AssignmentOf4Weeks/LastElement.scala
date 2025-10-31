package AssignmentOf4Weeks

import scala.annotation.tailrec

object LastElement extends App {
  val l = List(1,2,3,4,5)
  def lastElement(list:List[Int]) : Int = list match{
    case head :: Nil => head
    case _ :: tail  => lastElement(tail)
    case _  => throw new NoSuchElementException()
  }
  println(lastElement(l))

}
