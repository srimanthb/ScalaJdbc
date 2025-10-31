package AssignmentOf4Weeks

object Reverse extends App {
  val  a = List(1,2,3,4,5)
  def rev(list:List[Int]):List[Int] = {
    def reversed(r:List[Int],list:List[Int]):List[Int] = list match{
      case Nil =>r
      case head :: tail => reversed(head::r , tail)
    }
    reversed(Nil,list)
  }
  println(rev(a))

}
