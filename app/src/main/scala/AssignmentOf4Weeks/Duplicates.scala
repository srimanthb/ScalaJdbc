package AssignmentOf4Weeks

object Duplicates extends App {
  def dup(list:List[Int]):List[Int] = {
    def removing(l:List[Int],acc:List[Int]):List[Int] = l match {
      case Nil => acc
      case h :: t if(!acc.contains(h))=> removing(t,acc :+ h)
      case _ :: t => removing(t,acc)
    }
    removing(list,Nil)
  }
  println(dup(List(1,4,6,1,2,4)))
}
