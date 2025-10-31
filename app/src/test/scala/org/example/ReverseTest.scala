package org.example

import AssignmentOf4Weeks.Reverse
import org.scalatest.matchers.should.Matchers._
import org.scalatest.wordspec.AnyWordSpec

class ReverseTest extends AnyWordSpec{

  val reversed = Reverse

  " Reverse" should {
    " reverse the list " in {
      reversed.rev(List(1,2,3)) shouldBe List(3,2,1)
    }
//    "it should not be " in{
//      reversed.rev(List(1,2,3)) shouldBe List(1,2,3)
//
//    }
  }

}
