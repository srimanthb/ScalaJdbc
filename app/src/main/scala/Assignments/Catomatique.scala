package Assignments

class Oswald {
  val colour  = "Black"
  val food  = "Milk"
}
class Henderson {
  val colour  = "Ginger"
  val food  = "Chips"
}
class Quentin {
  val colour  = "Tabby and white"
  val food  = "Curry"
}

object Catomatique extends App {
  val o = new Oswald
  val h = new Henderson
  val q = new Quentin
  println(s"Oswald has ${o.colour} colour and eats ${o.food}")
  println(s"Henderson has ${h.colour} colour and eats ${h.food}")
  println(s"Quentin has ${q.colour} colour and eats ${q.food}")

}
