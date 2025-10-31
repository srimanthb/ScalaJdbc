package AssignmentOf4Weeks

object SecondLast extends App{
  val l = List(1, 1, 2, 3, 5, 8)
  def secondLastElement(l:List[Int]):Int = l match {
    case head::_::Nil => head
    case _:: tail => secondLastElement(tail)
    case _ => throw new NoSuchElementException("No element")
  }
  val a = List(1,0)
  println(secondLastElement(l))


}
