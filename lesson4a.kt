// class = blueprint 
class Person {
    // attriutes/ properties / characteristics
    var name : String = "Juma"
    var age : Int = 19
    var gender : String = "Male"
    // member funtions = behaviors / actions
    fun eat() {
        println("$name is eating")
    }
    fun sleep() {
        println("$name is sleeping")
    }
    fun speak() {
        println("$name can speak")
    }
}

fun main() {
    // create a person object of the Person class
    var myObject = Person()
    // access the function
    myObject.speak()
    myObject.sleep()
    println(myObject.name)
}