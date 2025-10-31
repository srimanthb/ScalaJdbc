package TestingClasses

trait Calculator {
  def divide(a:Int,b:Int):Int = {
    if(b!=0)  a/b
    else throw new ArithmeticException()
  }
}
