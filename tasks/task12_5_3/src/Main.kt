// Task 12.5.3: demo program for class with custom setter

import kotlinx.datetime.LocalDate

fun main() {

    val dateOfBirth = LocalDate.parse("1997-04-12")
    val person = Person("Bobby", dateOfBirth)
    println(person.name)
    person.name = ""
    println(person.name)

}