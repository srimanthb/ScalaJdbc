package org.example

import AssignmentOf4Weeks.Prime
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers._

class PrimeTesting extends AnyFlatSpec{

  val prime = Prime

   it should "be true " in {
      prime.isPrime(11) shouldBe true
    }


}
