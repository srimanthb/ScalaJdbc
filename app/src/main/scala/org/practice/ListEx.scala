package org.practice

object ListEx {
  def main(args:Array[String]): Unit ={
    val l:List[Any] = List(
      "String value",
      123,
      true,
      'c',
      ()
    )
    l.foreach(e => println(e))
  }
}
