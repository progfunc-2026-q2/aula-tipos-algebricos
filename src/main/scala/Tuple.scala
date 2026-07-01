package tuple

val point = (3.0, 4.0)
val mixedTuple = (42, "Hello", true)

@main def testPoint = {
    println(s"Point coordinates: x = ${point._1}, y = ${point._2}")
    println(s"Distance from origin: ${math.sqrt(point._1 * point._1 + point._2 * point._2)}")

    val updatedPoint = (point._1 + 1, point._2 + 1)
    println(s"Updated Point coordinates: x = ${updatedPoint._1}, y = ${updatedPoint._2}")
   
}

@main def testMixedTuple = {
    println(s"Mixed Tuple: ${mixedTuple._1}, ${mixedTuple._2}, ${mixedTuple._3}")
    println(s"Type of first element: ${mixedTuple._1.getClass.getSimpleName}")
    println(s"Type of second element: ${mixedTuple._2.getClass.getSimpleName}")
    println(s"Type of third element: ${mixedTuple._3.getClass.getSimpleName}")
}