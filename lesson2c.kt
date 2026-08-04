/*Else if state is a conditonal control structure that allows execution of one block of code if the specified condition is true, and an alternative block of code if the condition is false. */

fun main() {
    // syntax of if , else if , else statement
    // if(condition){}else if(condition){}else{}

    val temp = 30
    if (temp > 30) {
        println("hot")
    } else if (temp > 20 && temp <= 30) {
        println("warm")
    } else if (temp > 10 && temp <= 20) {
        println("cool")
    } else {
        println("cold")
            }

    // student's scorres
    val score = 80
    if (score >=80 && score < 100) {
        println('A')
    } else if (score >= 70 && score < 79) {
        println('B')
    } else if (score >= 60 && score < 69) {
        println('C')
    } else if (score >= 50 && score < 59) {
        println('D')
    } else {
        println('F')
    }
}


