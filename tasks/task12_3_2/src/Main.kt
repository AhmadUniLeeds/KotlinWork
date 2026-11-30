// Task 12.3.2: demo of Person class with secondary constructor

import kotlinx.datetime.LocalDate

fun main() {

    val birthDate = LocalDate(1997, 8, 23)
    val marriedPerson = Person("Joe", "1997-08-23").apply {
        isMarried = true
    }

    println("Name: ${marriedPerson.name}")
    println("Date of Birth: ${marriedPerson.birth}")
    println("Maital Status: ${marriedPerson.isMarried}")

}