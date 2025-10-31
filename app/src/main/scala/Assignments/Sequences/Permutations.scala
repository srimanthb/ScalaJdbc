package Assignments.Sequences

object Permutations extends App{
  val a = Seq("abc","def","ghijk")
  val b = a.flatMap(_.permutations.toList)
  println(b)

  val c = a.filter(x => x.length==3).map(_.permutations.toList)
  println(c)
  val e = Seq(1,2,3)
  val d = e.flatMap(n => Seq(n,n*10))
  println(d)

}
