package org.example

object FoldLeftExample extends App {
  val a = Seq(1,2,3,4)
  def foldLeft[A, B](seq: Seq[A], zero: B, f: (B, A) => B): B = {
    var result = zero
    seq.foreach { elt => result = f(result, elt) }
    result
  }
  def add(c:Int,b:Int) =c+b
  println(foldLeft(a,0,add))

}
