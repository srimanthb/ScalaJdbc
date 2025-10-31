package org.example

import AssignmentOf4Weeks.Calculator
import org.junit.Test
import org.junit.Assert.assertEquals
import org.scalatest.matchers.must.Matchers.contain
import org.scalatest.matchers.should.Matchers .convertToAnyShouldWrapper
class Ex {
  @Test
  def add() : Unit = {
   val result =  2 + 2
    result shouldBe 4
    assertEquals(4,result)
  }
}

class Calculation extends Calculator {

    val calc = new Calculator()
    val add = calc.calculator(2,"+",4)
  @Test
  def test() : Unit =  add shouldBe 6

  val list = List(1,2,3,4,5)
  @Test
  def containsEx(): Unit = list should contain (3)
}
