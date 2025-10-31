package org.example

class Student{
  def grade(marks:Int):String = {
    if(marks>=90) "Topper"
    else if(marks >=60 && marks<90) "Average"
    else if(marks >35 && marks<60) "Below Average"
    else "Fail"
  }
}
object StudentMain extends App{
  val student = new Student
  val marks = 95
  val result = student.grade(marks) match {
    case "Topper" => println("He is topper")
    case "Average" => println("Average student")
    case "Below Average" => println("Below average student")
    case _=> println("Failed")
  }
//  println(result)

  def grading(marks:Int) = marks match{
    case x if x>90 => println("Topper")
    case x if x>60 && x<90 => println("Average")
    case x if x>35 && x<60 => println("Just pass")
    case _ => println("Fail")
  }
//  grading(99)
  val x = List(1,2,3,4,5)
  val res = x.patch(1,List(10,20,30),2)
  println(res)
}
