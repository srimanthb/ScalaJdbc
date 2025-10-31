package scala99

object Palindrome extends App {
  val l = List(1,2,3,2,1)
  def ispalin[A](list:List[A]):Boolean = {
    list == list.reverse
  }
  if(ispalin(l))println("Palindrome") else println("nooo")
}
