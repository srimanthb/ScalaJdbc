package org.practice

object factorial extends App {
  def fact(l:Int) : Int = {
    def factorial(x:Int,y:Int): Int={
      if(x<=1) y
      else factorial(x-1,y*x)
    }
    factorial(l,1)
  }
  println(fact(5))
}
