package org.practice

class IsHasAEx {

}
trait P {
  def q:Q
}
sealed trait Q
case class R() extends Q
case class S() extends Q
