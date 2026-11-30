// Task 12.1: program that uses a Point object

fun main() {

    val p = Point(x = 2.0, y = 3.0)
    val newPoint = Point(x = 4.5, y = 7.0)
    println("Distance from the origin is ${p.distance()}")
    println("Distance from the point ${"(${p.x}, ${p.y})"} to point ${"(${newPoint.x}, ${newPoint.y})"} is ${p.distanceTo(newPoint)}")

}