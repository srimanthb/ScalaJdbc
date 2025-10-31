package tailRecursion

import scala.annotation.tailrec

object ReverseList extends App {
   val l = List(1,2,3,4)
  def reverseList[A](list:List[A]):List[A] = {
    @tailrec
    def rev(r:List[A],cur:List[A]):List[A] = cur match{
      case Nil => r
      case head :: tail => rev(head :: r , tail)
    }
    rev(Nil,list)
  }
  println(reverseList(l))
}
