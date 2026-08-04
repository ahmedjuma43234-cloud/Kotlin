// functions with parameters
fun main() {
    addNumbers(23, 45) //call the functions with arguments
    multiNumbers(45, 32)
}

fun addNumbers(a:Int, b:Int) {
    val ans = a + b
    println("The addition is $ans")
}

fun multiNumbers(c:Int , d:Int) {
    val answer = c * d
    println("the Multplication is $answer")
} 