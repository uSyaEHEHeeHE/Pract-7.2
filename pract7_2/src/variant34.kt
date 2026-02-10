fun main() {
    try {
        println("Введите k:")
        var kStr = readLine()
        if (kStr == null || kStr == "") {
            println("Ошибка: k не введено")
            return
        }
        var k = kStr.toDouble()

        println("Введите a (не может быть 0):")
        var aStr = readLine()
        if (aStr == null || aStr == "") {
            println("Ошибка: a не введено")
            return
        }
        var a = aStr.toDouble()
        if (a == 0.0) {
            println("Ошибка: a не может быть 0")
            return
        }

        println("Введите b:")
        var bStr = readLine()
        if (bStr == null || bStr == "") {
            println("Ошибка: b не введено")
            return
        }
        var b = bStr.toDouble()

        var D = b * b + 4 * k * a

        when {
            D > 0 -> {
                var x1 = (-b + Math.sqrt(D)) / (2 * k)
                var x2 = (-b - Math.sqrt(D)) / (2 * k)

                var y1 = k * x1 + b
                var y2 = k * x2 + b

                println("Две точки пересечения:")
                println("1. (x = $x1, y = $y1)")
                println("2. (x = $x2, y = $y2)")
            }
            D == 0.0 -> {
                var x = -b / (2 * k)
                var y = k * x + b

                println("Одна точка пересечения (касание):")
                println("(x = $x, y = $y)")
            }
            else -> {
                println("Нет точек пересечения (дискриминант < 0)")
            }
        }

    } catch (e: NumberFormatException) {
        println("Ошибка: введи нормальные числа!")
    } catch (e: Exception) {
        println("Ошибка")
    }
}