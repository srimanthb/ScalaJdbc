package AssignmentOf4Weeks

object ListAndMap extends App {
  val list = List(1, 2, 3, 4, 5)
  val map = Map("a" -> 1, "b" -> 2, "c" -> 3, "d" -> 4)
  println(list.map(x => x * 2))
  println(list.length)
  println(list.foldLeft(0)((a, b) => a + b))
  println(list.sum.+(2))
  println(list.sortWith((a, b) => a > b))
  println(list.max)

  println("-----------------------------------")
  println(map.max)
  println(map.contains("a"))
  println(map.keySet)
  println(map.values)
  println(map.get("a"))
  println(map.unzip)

}
