package Assignments.modellingDataWithTraits

sealed trait Source
case class BottledWater(size:Int,source:Source,cabonated:Boolean)
case class Well() extends Source
case class Spring() extends Source
case class Tap()  extends Source
