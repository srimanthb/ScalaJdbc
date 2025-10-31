package Assignments.chapter7

trait Equal[A] {
  def equal(a: A, b: A): Boolean
}

case class Person(name: String, email: String)

object Email extends Equal[Person] {

  override def equal(a: Person, b: Person): Boolean = {
    a.email == b.email
  }
}

object NameAndEmail extends Equal[Person] {

  override def equal(a: Person, b: Person): Boolean = {
    a.name == b.name && a.email == b.email
  }
}

object EqualMain extends App {
  def check[A](a: A, b: A)(implicit c: Equal[A]): Boolean =
    c.equal(a, b)

  implicit val emaincheck: Equal[Person] = Email
  implicit val nameANdEmaincheck: Equal[Person] = NameAndEmail

  val first = Person("Hello", "hello@gmail.com")
  val second = Person("Hai", "Hai@gmail.com")
  println(check(first, second)(Email))
}
