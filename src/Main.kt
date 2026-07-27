// Kotlin Assignment 1
// Student: Hiba Abo Shawish

fun main() {

    // Challenge A
    println("Challenge A")
    println("Sum from 1 to 10 = ${sumNumbers(10)}")

    // Challenge B
    println("\nChallenge B")
    println("Factorial of 5 = ${factorialIterative(5)}")

    // Challenge C
    println("\nChallenge C")
    println("Factorial using Lambda = ${factorialLambda(5)}")

    // Challenge D
    println("\nChallenge D")
    println("Factorial using Recursion = ${factorialRecursive(5)}")
}

// ----------------------------------------------------
// Challenge A
// Function to add all numbers from 1 to max
fun sumNumbers(max: Int): Int {

    var sum = 0

    for (i in 1..max) {
        sum += i
    }

    return sum
}

// ----------------------------------------------------
// Challenge B
// Iterative factorial function
fun factorialIterative(number: Int): Long {

    var result = 1L

    for (i in 1..number) {
        result *= i
    }

    return result
}

// ----------------------------------------------------
// Challenge C
// Lambda expression for factorial
val factorialLambda: (Int) -> Long = { number ->

    var result = 1L

    for (i in 1..number) {
        result *= i
    }

    result
}

// ----------------------------------------------------
// Challenge D
// Recursive factorial function
fun factorialRecursive(number: Int): Long {

    return if (number <= 1)
        1
    else
        number * factorialRecursive(number - 1)
}