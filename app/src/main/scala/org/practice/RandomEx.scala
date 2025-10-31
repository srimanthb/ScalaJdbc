package org.practice

import scala.util.Random

object RandomEx extends App{
  val x:Int = Random.nextInt(10)
  x match{
    case 1 => println("1")
    case 2 => println("2")
    case 10=> println("ten")
    case _=> println("Other")
  }
}
