package Assignments.forComprehensions

object Union extends App {
  val a = Set(1, 2, 3, 4)
  val b = Set(5, 6, 7, 8)

  def union[A](a: Set[A], b: Set[A]): Set[A] =
    a.foldLeft(b)((x, y) => x + y)

  println(union(b, a))

  val x = Map("a" -> 1, "b" -> 2)
  val y = Map("a" -> 2, "b" -> 4)

  def mapUnion[A](m1: Map[A, Int], m2: Map[A, Int]): Map[A, Int] = {
    m1.foldLeft(m2)((a, b) =>  a + b)
  }

  println(mapUnion(x, y))

}
