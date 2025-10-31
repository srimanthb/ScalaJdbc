package AssignmentOf4Weeks

object KthElement extends App {
  val list = List(1, 1, 2, 3, 5, 8)
  def find(k:Int,l:List[Int]):Int = {
    if(k<0 || k>l.length) throw new NoSuchElementException()
    else list(k)
  }
  println(find(4,list))

  var count = 0
  def kth(l:List[Int],e:Int): Int = l match{
    case h :: t  => if(count == e ){count+=1; h} else {
      count += 1
      kth(t,e)
    }
//    case _ :: t => {
//      count += 1
//      kth(t,e)
//    }
    case Nil =>0
  }
  println(kth(list,4))

//  def kthElement(l:List[Int],e :Int): Int = l match{
//    case _ :: _ if l.length-e => l(e)
//    case _ :: t => kthElement(t,e)
//  }
//  println(kthElement(list,4))
}
