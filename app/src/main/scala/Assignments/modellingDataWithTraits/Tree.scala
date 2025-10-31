package Assignments.modellingDataWithTraits

sealed trait Tree {
  def sum:Int = this match{
    case Leaf(e) => e
    case Node(l,r) => l.sum+r.sum
  }
}
case class Node(left:Tree,right:Tree) extends Tree{
  override def sum:Int = left.sum + right.sum
}
case class Leaf(element:Int) extends Tree{
  def double:Int = element * 2
}

object TreeMain extends App{
  val a = Node(Leaf(1),Leaf(2))
  println(a.sum)
}

