fun main() {
    try {
        println("Введите целое число x:")
        var xStr = readLine()
        if (xStr == null || xStr == "") {
            println("Ошибка: x не введено")
            return
        }
        var x = xStr.toInt()

        println("Введите целое число y:")
        var yStr = readLine()
        if (yStr == null || yStr == "") {
            println("Ошибка: y не введено")
            return
        }
        var y = yStr.toInt()

        println("Введите целое число m:")
        var mStr = readLine()
        if (mStr == null || mStr == "") {
            println("Ошибка: m не введено")
            return
        }
        var m = mStr.toInt()

        println("Введите целое число n:")
        var nStr = readLine()
        if (nStr == null || nStr == "") {
            println("Ошибка: n не введено")
            return
        }
        var n = nStr.toInt()

        if (n == 0) {
            println("Ошибка: n не может быть 0")
            return
        }

        var diff = x - y
        var remainder = m % n

        when {
            diff < remainder -> {
                x++
                println("Условие выполнено: $diff < $remainder")
                println("x увеличено на 1: x = $x")
            }
            else -> {
                println("Условие не выполнено: $diff >= $remainder")
                println("x не изменено: x = $x")
            }
        }

    } catch (e: NumberFormatException) {
        println("Ошибка: введи нормальные числа!")
    } catch (e: Exception) {
        println("Ошибка")
    }
}