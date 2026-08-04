// inheritance
open class Animal{
    fun eat(){
        println("The animal can eat")
    }
}

class Dog : Animal() {
    fun bark(){
        println("The dog can bark")
    }
}

fun main() {
    val myAnimal = Animal()
    val myDog = Dog()
    
    myAnimal.eat()
    myDog.eat()
}