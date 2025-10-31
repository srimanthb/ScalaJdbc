package org.example

import TestingClasses.{Payment, PaymentService}
import org.mockito.MockitoSugar.{mock, verify, when}
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers


class PaymentTest extends AnyFlatSpec with Matchers{

  "Payment" should "return the status of payment " in {
    val mockPayment = mock[Payment]
    val mockService = new PaymentService(mockPayment)

    when(mockPayment.payment(100.0)).thenReturn(true)

    mockService.pay(100.0) shouldBe "Payment Successfull"

    verify(mockPayment).payment(100.0)
  }

}
