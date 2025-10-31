package Assignments.chapter3

object CatsOnTheProwl extends App {
  println(ChipShop.willServe(new Cat("oswald","black","Chips")))
}

object ChipShop {
  def willServe(food: Cat): Boolean = {
    if (food.food == "Chips") true else false
  }
}
