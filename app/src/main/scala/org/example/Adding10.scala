package org.example

object Adding10 extends App{
  val a = List(5,4,2,1,3,6,8,9,7)

  for(i <- a){
    for(j <- a.head+1 to a.length){
      if(i+j == 10) println(i + " " + j)

    }
  }


}
