fun main() {
    try {
        println("Введите N1 (пропуски в первой группе):")
        var n1Str = readLine()
        if (n1Str == null || n1Str == "") {
            println("Ошибка: N1 не введено")
            return
        }
        var n1 = n1Str.toInt()
        if (n1 < 0) {
            println("Ошибка: количество пропусков не может быть отрицательным")
            return
        }

        println("Введите N2 (пропуски во второй группе):")
        var n2Str = readLine()
        if (n2Str == null || n2Str == "") {
            println("Ошибка: N2 не введено")
            return
        }
        var n2 = n2Str.toInt()
        if (n2 < 0) {
            println("Ошибка: количество пропусков не может быть отрицательным")
            return
        }

        println("Введите N3 (пропуски в третьей группе):")
        var n3Str = readLine()
        if (n3Str == null || n3Str == "") {
            println("Ошибка: N3 не введено")
            return
        }
        var n3 = n3Str.toInt()
        if (n3 < 0) {
            println("Ошибка: количество пропусков не может быть отрицательным")
            return
        }

        var minN = when {
            n1 <= n2 && n1 <= n3 -> n1
            n2 <= n1 && n2 <= n3 -> n2
            else -> n3
        }

        println("Группа 1: $n1 пропусков")
        println("Группа 2: $n2 пропусков")
        println("Группа 3: $n3 пропусков")
        println("Минимальное количество пропусков: $minN")

        when {
            minN < 10 -> println("Есть хорошая группа")
            else -> println("Нет хороших групп (все группы пропускают 10 и более часов)")
        }

    } catch (e: NumberFormatException) {
        println("Ошибка: введи целые числа!")
    } catch (e: Exception) {
        println("Ошибка")
    }
}