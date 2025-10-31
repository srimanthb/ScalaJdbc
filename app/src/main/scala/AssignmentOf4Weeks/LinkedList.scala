package AssignmentOf4Weeks

class LinkedList[A](var list: List[A] = List()) {
  def add(e : A) : List[A]  = {
    list  = list :+ e
    list
  }

  override def toString: String = list.toString()
}
object LinkedListMain extends App{
  val l = new LinkedList[Int]()
  l.add(20)
  l.add(40)
  println(l)
 // println(l.add(10))

  val s = new LinkedList[String]()
  println(s.add("Hello"))

}