package org.practice

import java.util.Date

trait Example3 {
def hello:String = " Hellooo"
}
object Ex3Main extends App{
   val a = new Example3{

   }
  println(a.hello)
  println(new Date().getTime)
}
