package Assignments.forComprehensions

object AddingThings extends App {
  def addingThings(a: Option[Int], b: Option[Int]): Option[Int] = {
    for {
      x <- a
      y <- b
    } yield {
      x + y
    }
  }
  println(addingThings(Some(9),Some(2)))

  println("Using map and flatmap")
  def adding(a:Option[Int],b:Option[Int]):Option[Int]={
    a.flatMap(x=>b.map(y => x+y))
  }
  println(adding(Some(4),Some(5)))
  println(adding(Some(4),None))

  println("overload")
  def addingThings(a: Option[Int], b: Option[Int],c:Option[Int]):Option[Int] = {
    for{
      x <- a
      y <- b
      z <- c
    } yield x + y + z
  }
  println(addingThings(Some(4),Some(5),Some(10)))
  println(addingThings(Some(4),Some(5),None))

  println("overload using map and flatmap")
  def adding(a: Option[Int], b: Option[Int],c:Option[Int]):Option[Int] = {
    a.flatMap(x => b.flatMap(y => c.map(z => x+y+z)))
  }
  println(adding(Some(4),Some(5),Some(10)))

  def divide(a:Option[Int],b:Option[Int]):Option[Int] = b match{
    case Some(0) =>None
    case _ => a.flatMap(x => b.map(y => x/y))
  }
  println(divide(Some(4),Some(3)))
  println(divide(Some(5),None))
  println(divide(Some(5),Some(0)))
}
