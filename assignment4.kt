// Using OOP create a class named Calculation ; substraction ,addition and multiplication
class Calculation {

    var number1 = 654
    var number2 = 345

    fun calc_subtraction(){
        val subtract = number1 - number2
        println("the answer is $subtract")
    }

    fun calc_add(){
        val addition = number1 + number2
        println("The answer is $addition")
    }

    fun calc_multipy(){
        val multiplication = number1 * number2
        println("the product is $multiplication")
    }
}


fun main () {
    var calculation = Calculation()
    calculation.calc_subtraction()
    calculation.calc_add()
    calculation.calc_multipy()
}