package AssignmentOf4Weeks

object Insert extends App{
  def inserting(l:List[Int],key:Int,value:Int):List[Int] = {
    def inner(list:List[Int],acc:List[Int],index: Int):List[Int] = list match{
      case Nil =>  if (index == key) acc :+ value else acc
      case h :: t => if (index == key) inner(t, acc :+ value :+ h, index + 1)
      else inner(t, acc :+ h, index + 1)
    }
    inner(l,Nil,0)
  }
  val l = List(1,2,4,5)
  println(inserting(l,2,6))

}

