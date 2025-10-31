package scala99

object LastElement extends App {
  val l = List(1,2,3,4,5)
  def last(list:List[Int]) : Int = list match{
    case head :: Nil => head
    case _ :: tail  => last(tail)
    case _  => throw new NoSuchElementException()
  }
  println(last(l))

}
