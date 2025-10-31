package tailRecursion

object LastElemet extends App{
  val l = List(1,2,3,4,5)
 def last[A](list:List[A]):A = list match{
   case head :: Nil => head
   case _ :: tail => last(tail)
   case _ => throw new NoSuchElementException
  }
  println(last(l))
}
