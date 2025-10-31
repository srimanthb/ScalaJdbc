package tailRecursion

object SecondLast extends App {
val l=List(1,2,3,4)
  def secondLast[A](list:List[A]):A = list match{
    case head :: _ :: Nil => head
    case _ :: tail => secondLast(tail)
    case _ => throw new NoSuchElementException()
  }
  println(secondLast(l))


}
