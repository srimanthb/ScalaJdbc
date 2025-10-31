package scala99

object LengthOfList extends App {
  val l = List(1,2,3,4,6,7)
  def length(list1:List[Int]):Int = {
    def count(c:Int,list:List[Int]):Int = list match{
      case Nil => c
      case _ :: tail => count(c+1,tail)
    }
    count(0,list1)
  }
  println(length(l))
}
