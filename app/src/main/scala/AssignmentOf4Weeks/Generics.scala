package AssignmentOf4Weeks

object Generics extends App {
  val l = List(4,2,3,5,6)
  var min = l(0)
  var max = l(0)

  def minimum(list:List[Int]):Int = {
    for(i <- list if(i<min)) min = i
    min
  }

  def maximum(list:List[Int]):Int = {
    for(i <- list if(i>max)) max = i
    max
  }

  println("minimum number is  " + minimum(l))
  println("maximum number is  " + maximum(l))

  def min2(list:List[Int]):Int = {
    val min = list.sortWith((a,b) => a < b)
    min.head
  }
  println(min2(l))

}
