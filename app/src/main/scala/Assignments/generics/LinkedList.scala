package Assignments.generics

import java.util

sealed trait LinkedList[A] {
  def length: Int = {
    this match {
      case Pair(_, tail) => 1 + tail.length
      case End() => 0
    }
  }
}

case class End[A]() extends LinkedList[A]

case class Pair[A](head: Int, tail: LinkedList[A]) extends LinkedList[A]

object LinkedListEx extends App {
  val example = Pair(1, Pair(2, Pair(3, End())))
  println(example.length == 3)
  println(example.tail.length == 2)
  println(End().length == 0)
  println(End().length)

  //  9004922357
}