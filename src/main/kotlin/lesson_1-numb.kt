package org.example

fun main() {
    val a = 5
    val b = 7
    val sum = a + b

    println(sum)

    val message = "Hello, world!"

    println(message::class.java.simpleName) // аналог typeof из js

    fun counterFun(initialValue: Int = 0, incrementFlag: Boolean = false, decrementFlag: Boolean = false ): Int {
        var counter = initialValue

        if (incrementFlag) {
            counter++
        }

        if (decrementFlag) {
            counter--
        }

        return counter
    }

    println(counterFun(5, true ))

    fun counterLoop(initialValue: Int = 0,): () -> Int {
        var counter = initialValue

        return {
            counter++
            counter
        }
    }

    val counter = counterLoop(0)

    println(counter()) // 1
    println(counter()) // 2

    class Counter(initialValue : Int = 0) {
        private var _count = initialValue

        fun next(): Int {
            _count++
            return _count
        }
    }

    val classCounter = Counter(7)

    println(classCounter.next()) // 6
    println(classCounter.next()) // 7
    println(classCounter.next()) // 8
}