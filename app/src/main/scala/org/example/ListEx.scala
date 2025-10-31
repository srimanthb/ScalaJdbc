package org.example

class ListEx {
 val l = List(1,2,3,4,5)
  def display(): Unit = {
    for(i<-l)
      if(i%2==0) println(i)
  }
}
object ListMain {
  def main(args:Array[String]): Unit = {
    val v= new ListEx()
    v.display()
  }
}
