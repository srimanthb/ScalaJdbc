package scala99

object KthElement extends App {
  val l = List(1, 1, 2, 3, 5, 8)
  def find(k:Int,l:List[Int]):Int = {
    if(k<0 || k>l.length) throw new NoSuchElementException()
    else l(k)
  }
  println(find(2,l))


}
