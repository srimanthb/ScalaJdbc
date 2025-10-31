
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers._
 import tailRecursion.Factorial


class FactorialTest extends AnyFlatSpec{

  val fact = Factorial

  "FactorialTest" should "factorial is " in {
      fact.factorial(5) shouldBe 120
  }

}
