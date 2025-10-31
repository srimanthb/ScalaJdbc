package scala99

object Flatten extends App {
  val l = List(List(1, 1), 2, List(3, List(5, 8)))
  def flatten(list:List[Any]):List[Any] = list flatMap {
    case x : List[_] => flatten(x)
    case e => List(e)
  }
  println(flatten(l))
}
