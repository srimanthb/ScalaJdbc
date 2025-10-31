package Assignments.modellingDataWithTraits

sealed trait TrafficLight {
  def next:TrafficLight = this match{
    case Red => Green
    case Green => Yellow
    case Yellow => Red
  }
}
case object Red extends TrafficLight{
  override def next:TrafficLight = Green
}
case object Green extends TrafficLight{
  override def next: TrafficLight = Yellow
}
case object Yellow extends TrafficLight{
  override def next : TrafficLight = Red
}
object TrafficLightMain extends App{

  println(Red.next)
}
