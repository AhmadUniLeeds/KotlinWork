// COMP2850 Portfolio: Week 4
// Triangle class

import kotlin.math.sqrt

class Triangle(val sideA: Double, val sideB: Double, val sideC: Double) {

    init {
        if (!isValidTriangle(Triple(sideA, sideB, sideC))) {
            throw IllegalArgumentException("Invalid Triangle")
        }
    }

    val perimeter: Double = trianglePerimeter(Triple(sideA, sideB, sideC))
    val semiPerimeter: Double = triangleSemiPerimeter(Triple(sideA, sideB, sideC))
    val area: Double = triangleArea(Triple(sideA, sideB, sideC))

    override fun toString(): String {
        return "Triangle($sideA, $sideB, $sideC)"
    }

}

typealias TriangleDimensions = Triple<Double,Double,Double>

fun isValidTriangle(triangle: TriangleDimensions): Boolean {

    val (a, b, c) = triangle

    if (a < 0.0 || b < 0.0 || c < 0.0) {
        return false
    }
    else if ((a < b + c) && (b < c + a) && (c < a + b)) {
        return true
    }
    else {
        return false
    }
}

fun triangleArea(triangle: TriangleDimensions): Double {

    if (isValidTriangle(triangle) == false) {
        throw IllegalArgumentException("Invalid Triangle")
    }

    val (a, b, c) = triangle

    val s = 0.5 * (a + b + c)
    val area = sqrt(s * (s - a) * (s - b) * (s - c))
    return area

}

fun trianglePerimeter(triangle: TriangleDimensions): Double {

    if (isValidTriangle(triangle) == false) {
        throw IllegalArgumentException("Invalid Triangle")
    }

    val (a, b, c) = triangle

    return a + b + c

}

fun triangleSemiPerimeter(triangle: TriangleDimensions): Double {

    if (isValidTriangle(triangle) == false) {
        throw IllegalArgumentException("Invalid Triangle")
    }

    val (a, b, c) = triangle

    return ((a + b + c) / 2)

}
