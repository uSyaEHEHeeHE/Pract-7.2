fun main() {
    try {
        println("Введите число a:")
        var aStr = readLine()
        if (aStr == null || aStr == "") {
            println("Ошибка: число a не введено")
            return
        }
        var a = aStr.toDouble()

        println("Введите число b:")
        var bStr = readLine()
        if (bStr == null || bStr == "") {
            println("Ошибка: число b не введено")
            return
        }
        var b = bStr.toDouble()

        println("Введите число c:")
        var cStr = readLine()
        if (cStr == null || cStr == "") {
            println("Ошибка: число c не введено")
            return
        }
        var c = cStr.toDouble()

        var maxNum: Double
        var minNum: Double

        maxNum = when {
            a >= b && a >= c -> a
            b >= a && b >= c -> b
            else -> c
        }
        minNum = when {
            a <= b && a <= c -> a
            b <= a && b <= c -> b
            else -> c
        }

        var P = (maxNum + minNum) / 2

        println("Максимум: $maxNum")
        println("Минимум: $minNum")
        println("Результат P = $P")

    } catch (e: NumberFormatException) {
        println("Ошибка: введи нормальные числа!")
    } catch (e: Exception) {
        println("Ошибка")
    }
}