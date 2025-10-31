package Assignments.variance

trait Vehicle { def brand:String}
case class Car(brand:String) extends Vehicle{
  def name:String = "Its car"
}
case class Bike(brand:String) extends Vehicle{
  def name:String = "Its Bike"
}
class Garage[+A](val vehicle:A) {
  def get:A = vehicle
}
class Mechanic[-A] {
  def repair(vehicle: A):String = s"Repairing $vehicle"
}
class Workshop[A](val item:A)
object VehicleMain extends App{
  val carGarage : Garage[Car] = new Garage(Car("Tata"))
  val vehicleGarage : Garage[Vehicle] = carGarage
  println(vehicleGarage.get.brand)

//  val carMechanic : Mechanic[Car] = new Mechanic[Car]
//  val vehicleMechanic : Mechanic[Vehicle] = carMechanic

  val vehicleMech : Mechanic[Vehicle] = new Mechanic[Vehicle]
  val carMech : Mechanic[Car] = vehicleMech
  println(carMech.repair(Car("Toyota")))

  val bikeWorkshop: Workshop[Bike] = new Workshop(Bike("GT"))
//  val vehicleWorkshop : Workshop[Vehicle] = bikeWorkshop
  println(bikeWorkshop.item.brand)

}

