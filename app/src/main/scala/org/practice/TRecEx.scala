package org.practice

import scala.annotation.tailrec

object TRecEx extends App {
  private def insertedSorted(list:List[Int], n:Int):List[Int]={
    @tailrec
    def loop(remaining:List[Int], acc:List[Int]):List[Int] = remaining match {
      case Nil =>(n :: acc)
      case head :: _ if n <= head => (n  +: remaining ::: acc)
      case head :: tail => loop(tail,head :: acc)
    }
    loop(list,Nil)
  }
  private val li = List(1,2,4,5)
  val n=3
  println(insertedSorted(li,n))
}
