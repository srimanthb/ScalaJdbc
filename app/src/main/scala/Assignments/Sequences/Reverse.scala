package Assignments.Sequences

object Reverse extends App{
  val s = Seq(1,2,3,4,5)
  val r = s.foldLeft(Seq[Int]()){
    (a,b) => b +:  a
  }
  println(r)
  def rev(l:Seq[Int],acc:Seq[Int]):Seq[Int] = l match {
    case Nil => acc
    case h::t => rev(t,h +: acc)
  }
  println(rev(s,List[Int]()))
}
