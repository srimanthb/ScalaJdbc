package AssignmentOf4Weeks

import scala.annotation.tailrec

object Pailindrome extends App{
  val l = List(10,20,30,20,10)
  def rev(list:List[Int]):List[Int] = {
    @tailrec
    def reverse(r:List[Int], list:List[Int]):List[Int] = list match{
      case Nil =>r
      case head :: tail => reverse(head::r , tail)
    }
    reverse(Nil,list)
  }
  println(if(rev(l) == l)"Palindrome" else "no")

}
