package scala99

object DropElemrnt extends App {
  val l = List('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k')
  val a = List(1,2,3,4,5,6)
  def drop[A](n: Int, list: List[A]): List[A] = {
    def loop(count: Int, cur: List[A]): List[A] = cur match {
      case Nil => Nil
      case _ :: tail if count == n => loop(1, tail)
      case head :: tail => head :: loop(count + 1, tail)
    }
    loop(1, list)
  }
  println(drop(3,a))
}
