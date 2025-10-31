package org.practice
object InsertingEx extends App {
  val l = List(1,2,4,5)
  val key = 3
//  val result = (l :+ key).sorted
//  println(result)
//  val r = (l :+ 8)
//  println(r(1))
  for(i <- l){
    if(i>key) print((l :+ key ))
  }

}
