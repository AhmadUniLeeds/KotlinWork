// Task 12.5.2: demo program for class with custom getter
import kotlinx.datetime.LocalDate

fun main() {

    val dateOfBirth = LocalDate.parse("1997-04-12")
    val person = Person("BoBBy", dateOfBirth)
    println(person.name)

}