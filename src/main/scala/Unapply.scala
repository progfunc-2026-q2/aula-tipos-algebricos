package unapply

class Point2(val x: Double, val y: Double)

object Point2 {
  def apply(x: Double, y: Double): Point2 = new Point2(x, y)

  def unapply(point: Point2): (Double, Double) = (point.x, point.y)
}

@main def testPoint2 = {
  val point = Point2(3.0, 4.0)
  val Point2(x, y) = point

  println(s"Point coordinates: x = $x, y = $y")
  println(s"Distance from origin: ${math.sqrt(x * x + y * y)}")

  val updatedPoint = Point2(x + 1, y + 1)
  println(s"Updated Point coordinates: x = ${updatedPoint.x}, y = ${updatedPoint.y}")
}