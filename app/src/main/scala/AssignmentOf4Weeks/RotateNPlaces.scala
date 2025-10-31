package AssignmentOf4Weeks

object RotateNPlaces extends App {
  val l = List(1,2,3,4,5,6)
  def rotate(list:List[Int],n:Int):List[Int] = {
    def rotateNPlaces(l:List[Int],acc:List[Int]):List[Int] = l match {
      case Nil => acc
      case h :: t if (list.length - t.length) == n => rotateNPlaces(t,t ::: (acc :+ h))
      case h :: t if(list.length - t.length) <= n    => rotateNPlaces(t,acc :+ h)
      case _ :: t => rotateNPlaces(t,acc)
    }
    rotateNPlaces(list,Nil)
  }
  println(rotate(l,1))
}
                   