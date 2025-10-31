package Assignments.Sequences

object DoItYourself extends App {
  println("Minimum")
  val s = Seq(4,5,3,2,1,7,7,2,3,1)
  println(s.min)

  println("Unique")
  val newSeq = Seq[Int]()
  def unique(count:Int,l: Seq[Int],acc:Seq[Int]): Seq[Int] = l match {
    case  Nil => acc
    case h :: t =>
      if(!acc.contains(h)) unique(count+1,t,h +: acc)
      else unique(count + 1,t,acc)
  }

    println(unique(0,s,newSeq))


  var n = Seq[Int]()
  for(i <- s){
    if(!n.contains(i)) {
      n= n :+ i
    }
  }
  println(n)
}
