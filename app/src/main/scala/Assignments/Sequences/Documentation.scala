package Assignments.Sequences

object Documentation extends App {
  val a = Seq(1,2,3,4)
  println(a.size)
  println(a.head)
  println(a.headOption)
  println(a.mkString(","))
  println(Some(1).isDefined)
  println(Some().isDefined)
  println(None.isEmpty)
  println(None.isDefined)

  val b = a.map(x => x*2)
  println(b)

  val c = a.filter(_%2==0)
  println(c)
  val d = "abc".permutations.toList
  println(d)
  for(i <- "abc".permutations)println(i)
}
