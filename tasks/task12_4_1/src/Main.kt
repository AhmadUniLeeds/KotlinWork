// Task 12.4.1: main program

fun main() {

    val point1 = Point(0.0, 0.0)
    val point2 = Point(5.0, 5.0)
    val circle = Circle(point1, 15.0)

    println("Area of Circle: ${circle.area()}")
    println("Perimeter of Circle: ${circle.perimeter()}")
    println("Circle contains point (${point2.x}, ${point2.y}): ${circle.contains(point2)}")

}