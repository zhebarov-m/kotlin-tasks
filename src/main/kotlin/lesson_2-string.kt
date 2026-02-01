package org.example

fun main() {
    val firstName = "Muhammad"
    val lastName = "Zhebarov"
    val greeting = "Hello"

    val fullName = "$firstName $lastName"

    println(greeting + ", " + firstName + " " + lastName + "!") // Hello, Muhammad Zhebarov!
    println("$greeting, $fullName! - interpolation")

    val multiString: String = """
        <html lang="ru">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1">
            <title>$firstName $lastName</title>
        </head>
        <body>
            <h1>$greeting</h1>
            <p>$fullName</p>
        </body>
        </html>
    """.trimIndent()

    val phrase = "And he said - \"This is Sparta\""

    println(multiString)
    println(phrase)
}