package com.example.giorgiandriadze

class Operations {

    //უდიდესი საერთო გამყოფი:
    fun greatestCommonDivisor(a: Int, b: Int) : Int {
        if (b == 0) {
            return a
        }
        return greatestCommonDivisor(b, a % b)

    }

    //უმცირესი საერთო ჯერადი:
    fun leastCommonMultiple(c: Int, d: Int): Int {

        return c * d / greatestCommonDivisor(c,d)
    }

    //შეიცავს თუ არა "$" სიმბოლოს?
    fun dollarSymbol(input: String): Boolean {
        return input.contains('$')
    }

    //რეკურსიული ფუნქცია:
    fun recursiveFunction(n: Int): Int {
        if(n <= 0) return 0
        return n + recursiveFunction(n - 2)
    }

    //შებრუნებული რიცხვი:
    fun reverseNumber(number: Int): Int {
        val convertString = number.toString().reversed()
        return convertString.toInt()
    }

    //პოლინდრომი:
    fun isPalindrome(input: String): Boolean {
        val reversed = input.reversed()
        return input == reversed
    }
}

fun main() {

    val a = 18
    val b = 30
    val c = 12
    val d = 8
    val Dollar = "I have earned 200$ yesterday"
    val number = 100

    //უდიდესი საერთო გამყოფი:
    val GCD = Operations().greatestCommonDivisor(a, b)
    println("Greatest common divisor of $a and $b is: $GCD")

    //უმცირესი საერთო ჯერადი:
    val LCM = Operations().leastCommonMultiple(c,d )
    println("Least common multiple of $c and $d is: $LCM")

    //შეიცავს თუ არა "$" სიმბოლოს?
    println("Does it contain dollar symbol?" + " " + Operations().dollarSymbol(Dollar))

    //რეკურსიული ფუნქცია:
    val sumEven = Operations().recursiveFunction(number)
    println("Sum of even numbers up to $number is: $sumEven")

    //შებრუნებული რიცხვი:
    val numberExample = 10220
    val reversed = Operations().reverseNumber(numberExample)
    println("Number Example: $numberExample")
    println("Reversed Number: $reversed")

    //პოლინდრომი:
    println("Palindrome true/false?" + " " + Operations().isPalindrome("madam"))
    println("Palindrome true/false?" + " " + Operations().isPalindrome("hello"))
}