package org.practice

trait example[A]{
def hasNext:Boolean
  def next:Int
}
class IteratorEx(val to:Int) extends example[Int] {
  private var current = 0
  override def hasNext: Boolean = current<to

  override def next: Int =
    if(hasNext){
      val t = current
      current += 1
      t
    }
    else{
      0
    }
}
object IteratorExMain extends App{
  val a = new IteratorEx(10)
//  println(a.next)
//  println(a.next)
  while(a.hasNext){
    println(a.next)
  }
}

