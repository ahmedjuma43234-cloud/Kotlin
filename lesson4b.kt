// Use OOP to find the area of a square 
class Area {
    var side = 24
    // function
    fun calculate_area(){
        val area = side * side
        println("The area of a square is $area")
    }
// end of class
}

class Perimeter {
    var width = 12
    var length = 38
    
    fun calculate_perimetr() {
        val perimeter = 2 * width + 2 * length
        println("the perimeter of a square is $perimeter")
    }

}

fun main (){
    var squareArea = Area()
    squareArea.calculate_area()

    var perimeterSquare = Perimeter()
    perimeterSquare.calculate_perimetr()
}