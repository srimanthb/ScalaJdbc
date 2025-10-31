package AssignmentOf4Weeks

object DropElement extends App{
    val c = List('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k')
    val i = List(1,2,3,4,5,6)
    def dropElement[A](n: Int, list: List[A]): List[A] = {
      def looping(count: Int, cur: List[A]): List[A] = cur match {
        case Nil => Nil
        case _ :: tail if count == n => looping(1, tail)
        case head :: tail => head :: looping(count + 1, tail)
      }
      looping(1, list)
    }
    println(dropElement(3,i))

}
