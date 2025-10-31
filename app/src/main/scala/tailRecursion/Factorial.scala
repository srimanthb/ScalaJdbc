package tailRecursion

import scala.annotation.tailrec

object Factorial extends App {
 def factorial(y:Int):Int={
   @tailrec
   def fact(x:Int,acc:Int):Int={
     if (x<=1) acc
     else fact(x-1,x*acc)
   }
   fact(y,1)
 }
  println(factorial(5))
}

