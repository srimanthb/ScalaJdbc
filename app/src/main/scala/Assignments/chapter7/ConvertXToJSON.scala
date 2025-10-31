//package Assignments.chapter7
//
//sealed trait JsValue {
//  def stringify: String
//}
//final case class JsObject(values: Map[String, JsValue]) extends JsValue {
//  def stringify = values.map { case (name, value) => "\"" + name + "\":" + value.stringify }
//    .mkString("{", ",", "}")
//}
//final case class JsString(value: String) extends JsValue {
//  def stringify = "\"" + value.replaceAll("\\|\"", "\\\\$1") + "\""
//
//}
//
//    trait JsWriter[A] {
//  def write(value: A): JsValue
//}
//
//object JsUtil {
//  def toJson[A](value: A)(implicit writer: JsWriter[A]) =
//    writer rite value
//}
//
//implicit object AnonymousWriter extends JsWriter[Anonymous] {
//  def write(value: Anonymous) = JsObject(Map(
//    "id" -> JsString(value.id),
//    "createdAt" -> JsString(value.createdAt.toString)
//  ))
//}
//implicit object UserWriter extends JsWriter[User] {
//  def write(value: User) = JsObject(Map(
//    "id" -> JsString(value.id),
//    "email" -> JsString(value.email),
//    "createdAt" -> JsString(value.createdAt.toString)
//  ))
//}
//object ConvertXToJSON {
//
//}
