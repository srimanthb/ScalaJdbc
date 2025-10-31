package Assignments.chapter3

class Counter(val count:Int){
def inc = new Counter(count+1)
  def dec = new Counter(count-1)
  def inc(x:Int) = new Counter(count+x)
  def dec(y:Int) = new Counter(count- y)

  def adjust(b:Adder) = {
    new Counter(b.add(count))
  }
}
object CounterMain extends App{
  val a=new Counter(10).inc.dec(10).inc.inc.count
  println(a)
  val b = new Counter(20).adjust(new Adder(10)).count
  println(b)
}
class Adder (val amount:Int){
  def add(in:Int) = in + amount
}
