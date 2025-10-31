package org.example

object Demo3 extends App {
  val x:Int = 0
  if(x < 0)
    println(x)
  else
    printWarning()
  private def printWarning():Unit ={
    println("Warning")
  }

}
