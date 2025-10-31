package org.practice

object FoldLeftEx extends App {
  val l = List(1,2,3,4,5)
  val sum = l.foldLeft(0)((c,n)=>c+n)
  println(sum)
  val rev = l.foldLeft(List[Int]())((c,n)=>n :: c)
  println(rev)
}
