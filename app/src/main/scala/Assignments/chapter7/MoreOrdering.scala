package Assignments.chapter7

object MoreOrdering extends App{

  implicit val absOrdering =
    Ordering.fromLessThan[Int]((a,b) => Math.abs(a)<Math.abs(b))

  println(List(-4, -1, 0, 2, 3).sorted(absOrdering))
  println(List(-4, -3, -2, -1).sorted(absOrdering))
}
