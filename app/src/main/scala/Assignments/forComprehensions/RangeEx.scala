package Assignments.forComprehensions

object RangeEx extends App {

  for (i <- 1 until 10) {
    print(i + " ")
  }
  println("___________________________")

  for (i <- 1 until 10 by 2) {
    print(i + " ")
  }
  println()
  println("___________________________")
  for (i <- 10 until 1 by -1) {
    println(i + " bottles of beer on the wall!")
  }
  println("___________________________")

  for (i <- (1 until 10 by 2) ++ (20 until 30 by 3)) {
    print(i + " ")
  }
  println()
  println("___________________________")
}
