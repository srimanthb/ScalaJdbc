package Assignments.chapter7


object ImplicitClassEx extends App {
  implicit class ExtraStringMethods(str : String) {
    val vowels  = Seq('a', 'e', 'i', 'o', 'u')
    def noOfVowels(): Int = {
      str.count(vowels contains _)
    }
  }
  println("the quick brown fox".noOfVowels())
}
