package org.example

class MatchEx {
  val day:String = "Monday"
  def days(): Unit = {
    day match {
      case "Monday" => println("Week started")
      case "Saturday" | "Sunday" => println("Weekend")
      case _ => println("Noraml day in week")
    }
  }
}
object MatchMain {
  def main(args:Array[String]): Unit = {
    val v = new MatchEx()
    v.days()
  }
}
