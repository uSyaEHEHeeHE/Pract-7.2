fun main (){
    try {
        println("Введите координату x:")
        var xStr = readLine()
        if (xStr == null || xStr == ""){
            println("Ошибка: x не введено")
            return
        }
        var x = xStr.toDouble()

        println("Введите координату y:")
        var yStr = readLine()
        if (yStr == null || yStr == ""){
            println("Ошибка: y не введено")
            return
        }
        var y = yStr.toDouble()

        var chetvert = when {
            x > 0 && y > 0 -> "I четверти"
            x < 0 && y > 0 -> "II четверти"
            x < 0 && y < 0 -> "III четверти"
            x > 0 && y < 0 -> "IV четверти"
            x == 0.0 && y == 0.0 -> "Начало координат"
            x == 0.0 -> "На оси Y"
            y == 0.0 -> "На оси X"
            else -> "Ошибка определения"
        }
        println("Точка ($x, $y) находится в: $chetvert")
    }
    catch (e: NumberFormatException) {
        println("Ошибка: введи нормальные числа!")
    } catch (e: Exception) {
        println("Ошибка")
    }
}