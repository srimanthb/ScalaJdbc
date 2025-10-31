package Assignments.caseClass

case class Counter(count:Int=0) {
  def inc = copy(count = count +1)
  def dec = copy(count = count-1)
  def inc(x:Int)=copy(count=count+x)
  def dec(x:Int) = copy(count = count-x)
}
object CounterMain extends App{
  val a = Counter().inc(10).inc.dec(5).dec.dec.count
  println(a)
}
