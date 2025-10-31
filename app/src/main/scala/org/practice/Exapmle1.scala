package org.practice

abstract class Exapmle1 {
  val msg: String
}
class Aa extends Exapmle1{
  val msg = "From class A"
}
trait Bb extends Exapmle1{
  val loudmsg = msg.toUpperCase()
}
class Cc extends Aa with Bb
object Dd extends App{
  val d = new Cc
  println(d.msg)
  println(d.loudmsg)

}