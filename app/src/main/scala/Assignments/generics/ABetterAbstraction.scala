//package Assignments.generics
//
//case class End() extends IntList
//
//case class Pair(head:Int,tail:IntList) extends IntList
//
//sealed trait IntList {
//  def fold(end:Int,f:(Int,Int)=>Int):Int =this match {
//    case End() =>end
//    case Pair(h,t) =>
//
////      println("loop started")
////      println(t.sum)
//      f(h, t.fold(end, f))
//  }
//  def sum:Int = {
//    fold(0,(h,t) => h+t)
//  }
//  def product:Int = {
//    fold(1,(h,t) => h*t)
//  }
//}
//object ABetterAbstraction extends App {
//  val example = Pair(1, Pair(2, Pair(3, Pair(4,End()))))
//  println(example.sum)
//}
//
