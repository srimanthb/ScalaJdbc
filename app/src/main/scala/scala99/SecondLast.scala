package scala99

object SecondLast extends App {
  val l = List(1, 1, 2, 3, 5, 8)
  def secondLast(l:List[Int]):Int = l match {
    case head::_::Nil => head
    case _:: tail => secondLast(tail)
    case _ => throw new NoSuchElementException()
  }
  val a = List(1,0)
  println(secondLast(l))

}
