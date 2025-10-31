package AssignmentOf4Weeks

object Prime extends App{

  def isPrime(num:Int) = {
      for (i <- 2 to num / 2) {
        if (num % i == 0) false
      }
      true
    }

  println(isPrime(-10))

  def isItPrime(n : Int) = {
    n > 1 && (2 until n).forall(x => n % x != 0)
  }
  println(isItPrime(23))
}
