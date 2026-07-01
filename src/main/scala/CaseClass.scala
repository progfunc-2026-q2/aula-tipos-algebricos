package caseClass

case class Point(x: Double, y: Double)

@main def testPoint = {
    val p1 = Point(3.0, 4.0)
    val p2 = Point(5.0, 6.0)

    println(p1)
    println(p1.x)
    println(p1.y)
    println(p1 == p2)

    val p3 = p1.copy(y = 5.0)

    println(p1)
    println(p2)
    println(p3) 
}