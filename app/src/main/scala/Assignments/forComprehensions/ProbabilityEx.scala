package Assignments.forComprehensions


case class Distribution[A](l:List[(A,Double)])

object Distribution {
  def uniform[A](list:List[A]) : Distribution[(A)] = {
    val x = 1.0 / list.length
    Distribution(list.map(y => y -> x))
  }
}
object ProbabilityEx extends App{
  val list = List(1,2,3,4,5)
  val str = List("One","Two","Three")
  println(Distribution.uniform(list))
  println(Distribution.uniform(str))
  
}
