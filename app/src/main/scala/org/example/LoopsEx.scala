package org.example

class LoopsEx {
 def ex(n: Int): Unit = {
   for(i <- 1 to 10) if (i%2==0) println(i)
 }
}
object LoopsMain {
  def main(args:Array[String]): Unit = {
    val v=new LoopsEx()
    v.ex(10)
  }
}
