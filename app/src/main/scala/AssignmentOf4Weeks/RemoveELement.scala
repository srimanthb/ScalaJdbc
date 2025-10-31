package AssignmentOf4Weeks

object RemoveELement extends App {
  val l = List(1,2,3,4,5,6)

  def remove(list:List[Int],e:Int):List[Int] = {
    def removeELement(x:List[Int],y:List[Int]) : List[Int] = x match{
      case Nil => y
      case h :: t if h == e => removeELement(t,y)
      case h :: t => removeELement(t, y :+ h)
    }
    removeELement(list,Nil)
  }
  println(remove(l,3))

}
