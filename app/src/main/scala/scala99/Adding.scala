package scala99

object Adding extends App{

  val a = List(5,2,3,4,5,6,7)
  val target = 10

  val res = for{
    i <- a
    j <- a.head+1 to a.length
  } if(i+j==target) println(i+" "+j)

}
