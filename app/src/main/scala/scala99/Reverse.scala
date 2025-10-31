package scala99

object Reverse extends App {
  val  l = List(1,2,3,4,5)
  def rev(list:List[Int]):List[Int] = {
    def reverse(r:List[Int],list:List[Int]):List[Int] = list match{
      case Nil =>r
      case head :: tail => reverse(head::r , tail)
    }
    reverse(Nil,list)
  }
  println(rev(l))
  }


