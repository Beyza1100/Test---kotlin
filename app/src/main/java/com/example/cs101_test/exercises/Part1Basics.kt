package com.example.cs101_test.exercises

object Part1Basics {
    // ---------------------- EXERCISE 1
    // Declare a mutable variable called 'temperature' of type Int and assign it a value of 25.

    //Exercise 1 - svar:

    //Mutable variabel (kan ændres)
    var temperature: Int = 25
    // --> Var betyder den kan ændres senere.


    // ---------------------- EXERCISE 2
    // Declare an immutable variable called 'greeting' of type String and assign it a value of "Hello, Kotlin!".

    //Exercise 2 - svar:

    // Immutable variabel (kan ikke ændres)
    val greeting: String = "Hello, Kotlin!"
    // --> Val betyder den kan IKKE ændres.


    // ---------------------- EXERCISE 3
    // Print on separate lines the variables from exercise 1 and 2.

    //Exercise 3 - svar:
    fun printVariables() {

        // Printer temperature
        println(temperature)

        // Printer greeting
        println(greeting)
    }


    // ---------------------- EXERCISE 4
    // Complete the function to convert a string to uppercase and return it.

    // Exercise 4 - svar:
        fun convertToUpperCase(input: String): String {
            return input.uppercase()
        }
    //input = den tekst der kommer ind i funktionen
    //.uppercase() = laver teksten om til STORE BOGSTAVER
    //return = sender den nye tekst tilbage


    // ---------------------- EXERCISE 5
    // Write a function to check if a number is even or odd and return true if even and false if odd.

    //Exercise 5 - svar:

    fun isEven(number: Int): Boolean {
        return number % 2 == 0
    }

    // ---------------------- EXERCISE 6
    // Create a function to find the second largest number in a list.

   // Exercise 6 - svar:
   fun secondLargest(list: List<Int>): Int {

       // Hvis listen har mindre end 2 tal → fejl
       if (list.size < 2) {
           throw IndexOutOfBoundsException()
       }

       // Sorterer fra størst til mindst
       val sortedList = list.sortedDescending()

       // Returnerer næststørste tal (index 1)
       return sortedList[1]
   }


    // ---------------------- EXERCISE 7
    // Create a function that takes a name as a parameter and returns "Hello, <name>!".
    //Exercise 7 - svar:

    fun greetUser(name: String): String {
        return "Hello, Beyza!"
    }


    // ---------------------- EXERCISE 8
    // Create a function to find the maximum value in a list.
    fun findMax(numbers: List<Int>): Int {
        // Your code here
        return 0
    }

    // ---------------------- EXERCISE 9
    // Create a function to get the value for a given key from a map.

    //Exercise 9 - svar:
    fun getValue(map: Map<String, Int>, key: String): Int? {
        return map[key]
    }


    // ---------------------- EXERCISE 10
    // Create a function that calculates the area of a rectangle given its length and width.

    //Exercise 10 - svar
    fun calculateArea(length: Double, width: Double): Double {
        return length * width
    }


    // ---------------------- EXERCISE 11
    // Create a function that checks if a number is positive and returns a boolean. 0 is not positive.

    //Exercise 11 - svar:
    fun isPositive(number: Int): Boolean {
        return number > 0
    }



    // ---------------------- EXERCISE 12
    // Create a function to calculate the average of an array of doubles.
    //Exercise 12 - svar:
    }
    fun calculateAverage(numbers: Array<Double>): Double {

        // Vi laver en variabel der skal gemme summen af alle tallene
        var sum = 0.0

        // Vi går igennem hvert tal i arrayet
        for (number in numbers) {

            // Læg det nuværende tal til summen
            sum += number
        }

        // Til sidst dividerer vi summen med hvor mange tal der er
        // numbers.size betyder "antal elementer i arrayet"
        return sum / numbers.size
    }



    // ---------------------- EXERCISE 13
    // Create a function that filters out negative numbers from a list.

  //Exercise 13 - svar:
fun filterNegativeNumbers(numbers: List<Int>): List<Int> {

    // Vi laver en tom liste til at gemme de tal vi vil beholde
    val result = mutableListOf<Int>()

    // Vi går igennem hvert tal i listen
    for (number in numbers) {

        // Hvis tallet er 0 eller større
        if (number >= 0) {

            // Så tilføjer vi det til den nye liste
            result.add(number)
        }
    }

    // Til sidst returnerer vi den nye liste
    return result
}


    // ---------------------- EXERCISE 14
    // Create a function that returns a map of characters to their frequency in a string.
    // Ignore numbers, punctuation and all that is not a character A-Z or a-z.
    // Example:
    //      Input: "hello, world"
    //      Expected Output: {h=1, e=1, l=3, o=2, w=1, r=1, d=1}
    fun charFrequency(str: String): Map<Char, Int> {
        // Your code here
        return mapOf()
    }
