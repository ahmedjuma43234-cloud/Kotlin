// Looping statements allow us to repeat a block of code multiple times. 
// tpyes of loops in kotlin are for loop, while loop and do while loop. 
// the difference between for loop and while loop is that for loop execute a block of code for a specific number of times, while while loop executes and repeats a block of code as long as the condition is true.

fun main() {
    // for loop
    for (counter in 1..10) {
        println("counter is $counter")
}

// Q5
// for loop sum of numbers from 1 to 100
var sum = 0
for (num in 1..100) {
    sum = sum + num
    }
     println("sum is $sum")
}