package AssignmentOf4Weeks

object Flatten extends App{
  val l = List(1,List(2,List(3,List(4))))

  def flatten(list:List[Any]) : List[Any] = list flatMap {
    case x:List[_] => flatten(x)
    case y => List(y)
  }
  println(flatten(l))

}
