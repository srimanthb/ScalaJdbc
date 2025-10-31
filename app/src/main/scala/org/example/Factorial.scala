package org.example

object Factorial extends App{
  def factorial(n:Int) : Int = {
    if (n == 0) 1
    else n*factorial(n-1)
   }
  println(factorial(6))

  def factorial1(n:Int) : Int = {
    def fact(i : Int,acc : Int):Int  = {
      if(i == 0) acc
      else fact(i-1,acc*i)
    }
    fact(n,1)
  }
  println(factorial1(6))
}