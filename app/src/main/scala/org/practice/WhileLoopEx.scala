package org.practice

import scala.io.StdIn.{readInt, readLine}
class Bank (var balance:Int){
  def deposit(amount:Int): Int = {
   balance+=amount
    balance
  }
  def withdraw(amount:Int):Int = {
    if(amount>balance) 0
    else balance- amount
  }
  def showBalance():Int={
      balance
  }
  def exit():Boolean={
    false
  }
}
object WhileLoopEx extends App {
  val a = new Bank(1000)
  var cond:Boolean=true
  while(cond){
    val option = readLine("Enter your choice : ").toInt
    option match{
      case 1 => println(s"Deposited amount successfully ${a.deposit(100)}")
      case 2 => println(s"Withdraw successfull ${a.withdraw(100)}")
      case 3 => println(s"Your balance is ${a.showBalance()}")
      case 4 => {
        println("Bye")
        cond=false
      }
    }
  }

}
