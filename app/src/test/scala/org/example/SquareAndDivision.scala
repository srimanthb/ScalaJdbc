package org.example

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class SquareAndDivision {

  def square(x : Int) : Int = x * x

  def division(x : Int , y : Int) : Double = x/y

}

class SquareAndDivisionTest extends AnyFlatSpec with Matchers{

  val sq = new SquareAndDivision

  "SquareAndDivision" should "return the value " in {
    sq.square(6) shouldBe 36


  }

//  "SquareAndDivision" should "Throw an exception" in {
//    intercept[ArithmeticException] {
//      sq.division(2, 1)
//    }
//  }
}