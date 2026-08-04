// use IF ELSE IF ELSE statement to find the largest number among three numbers
fun main() {
    val a = 40
    val b = 2
    val c = 13
    var largest = 0
    if (a > b && a > c) {
        largest = a
    } else if (b > a && b > c) {
        largest = b
    } else {
        largest = c
    }
    println{"Largest number is $largest"}
}