package tailRecursion

object LengthOfList extends App {
 val l = List(1,2,3,4,5,6,7,8)
  def length[A](list:List[A]):Int = {
    def lengthOfList(count:Int,ls:List[A]):Int = ls match{
      case Nil => count
      case _:: tail => lengthOfList(count+1,tail)
    }
    lengthOfList(0,list)
  }
  println(length(l))
}
