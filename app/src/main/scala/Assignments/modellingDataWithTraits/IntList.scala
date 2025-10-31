package Assignments.modellingDataWithTraits

trait IntList {
  def length: Int = this match {
    case End => 0
    case Pair(_, t) => 1 + t.length
  }
  def sum:Int = this match {
    case End => 0
    case Pair(h,t) => h+t.sum
  }
  def product:Int = this match{
    case End => 1
    case Pair(h,t) => h*t.product
  }
  def double:IntList = this match {
    case End => End
    case Pair(h,t) => Pair(h*2,t.double)

  }
}
case object End extends IntList
case class Pair(h:Int,t:IntList) extends IntList

object IntListMain extends App{
  val list = Pair(1,Pair(2,Pair(3,Pair(4,End))))
  println(list.length)
  println(list.sum)
  println(list.product)
  println(list.double)

}

