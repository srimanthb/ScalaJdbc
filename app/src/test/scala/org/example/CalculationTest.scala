package org.example

import TestingClasses.Calculator
import org.mockito.scalatest.MockitoSugar
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class CalculationTest extends AnyFlatSpec with Matchers with MockitoSugar{

  "Calculator" should "divide the numbers " in {
    val mockCalculator = mock[Calculator]
    doReturn(100).when(mockCalculator).divide(4, 2)


    val result = mockCalculator.divide(4, 2)
    result shouldBe 100
  }

    "Calculator" should "throw an exception" in {
    val mockCalculator = mock[Calculator]
      doThrow(new ArithmeticException()).when(mockCalculator).divide(4, 0)

      an[ArithmeticException] should be thrownBy mockCalculator.divide(4,0)
    }

}
