package scala99

object CreateDuplicate extends App {
  val l = List('a','b','c','c','d')
  def duplicate[A](list:List[A]):List[A] = list flatMap{
     e => List(e,e)
  }
  println(duplicate(l))
}
