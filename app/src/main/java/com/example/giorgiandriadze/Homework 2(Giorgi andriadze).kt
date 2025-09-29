package com.example.giorgiandriadze

import kotlin.random.Random

fun main() {

    //   Restart program:
    var restartProgram = true

    while (restartProgram) {

        //   X სტრინგის შეყვანა:
        println("Enter X String: ")
        val xString = readlnOrNull() ?: ""

        //   Y სტრინგის შეყვანა:
        println("Enter Y String: ")
        val yString = readlnOrNull() ?: ""

        //   ოპერაციის ტიპის დამატება:
        println("Enter operation type: (/, *, %,)")
        val operationType = readlnOrNull() ?: ""

        //   ციფრების ამოღება X და Y სტრინგებიდან:
        val xNumber = xString.filter { it.isDigit() }
        println("Filtered number from X String is: $xNumber")

        val yNumber = yString.filter { it.isDigit() }
        println("Filtered number from Y String is: $yNumber")

        //   X და Y რიცხვები შერჩევითობის პრინციპით + Int-ში გადაყვანა:
        val xRandom = if (xNumber.isEmpty()) {
            Random.nextInt(-127, 129)
        } else {
            xNumber.toInt()
        }


        val yRandom = if (yNumber.isEmpty()) {
            Random.nextInt(-127, 129)
        } else {
            yNumber.toInt()
        }


        // გამოსახულების გამოთვლა:
        val calculation = when (operationType) {
            "/" -> xRandom / yRandom.toDouble()

            "*" -> xRandom * yRandom

            "%" -> xRandom % yRandom

            else -> "Choose the correct calculation type!"
        }

        println("Result of calculation: $calculation")
        println("Factorial operation is missing... :(")

        //   ოპერაციის შედეგის ჩვენება:
        val operationName = when (operationType) {
            "/" -> "Division"
            "*" -> "Multiplication"
            "%" -> "Modulo"
            else -> "Unknown operation"
        }

        println("X and Y $operationName is: $calculation")

        // Final - restart program?
        println("Do you want to restart program? <Y/N>?")
        val answer = readlnOrNull()

        if (answer == "Y") {
            println("Let's move to the first point!")
            restartProgram = true
        }
        else {
            println("Let's move to the tenth point - finish!")
            restartProgram = false
        }

    }
}