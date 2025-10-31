package Assignments.variance

sealed trait A {
  def foo:String
}
case class B() extends A{
  override def foo = "Its B"
}
case class C() extends A{
  override def foo = "Its C"
}

object PolymorphismEx extends App {
  val a = B()
  println(a.foo)

  val c = C()
  println(c.foo)

}
