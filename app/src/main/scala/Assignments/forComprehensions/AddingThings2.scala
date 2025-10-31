package Assignments.forComprehensions

object AddingThings2 extends App {
  val opt1 = Some(1)
  val opt2 = Some(2)
  val opt3 = Some(3)
  val seq1 = Seq(1)
  val seq2 = Seq(2)
  val seq3 = Seq(3)
  val result = for{
    a <- opt1
    b <- opt2
    c <- opt3
  } yield a + b + c
  println(result)

  val seqRes = for{
    a <- seq1
    b <- seq2
    c <- seq3
  } yield a + b + c
  println(seqRes)

}

