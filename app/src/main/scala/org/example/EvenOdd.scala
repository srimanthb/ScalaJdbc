package org.example

class EvenOdd (val num:Int){
  def isEven(): String = {
    if (num % 2 == 0) "Even" else "Odd"
  }
}
object EvenMain {
  def main(args:Array[String]): Unit = {
    val v = new EvenOdd(12)
    println(v.isEven())

    val a = Ordering.fromLessThan[Int](_<_)
    println(List(2,5,4,1).sorted(a))
  }
}
