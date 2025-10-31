package tailRecursion

object Insert extends App{
  def inserting(l:List[Int],key:Int,value:Int):List[Int] = {
    def inner(list:List[Int],acc:List[Int]):List[Int] = list match{
      case Nil => acc
      case _ :: tail => if(value == tail) inner(tail,key +: acc) else inner(tail,acc)
    }
    inner(l,Nil)
  }
  val l = List(1,2,4,5)
  println(inserting(l,2,6))

}
