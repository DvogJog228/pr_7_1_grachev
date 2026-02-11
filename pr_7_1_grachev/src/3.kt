import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

fun main() {
    // Ввод значения x
    println("Введите значение x (в радианах для ctg и sin):")
    val x = readLine()?.toDoubleOrNull() ?: return

    // Проверка на область определения ctg(x) (sin(x) != 0)
    if (sin(x) == 0.0) {
        println("Ошибка: ctg(x) не определён, так как sin(x) = 0")
        return
    }

    // Вычисление ctg(x) = cos(x) / sin(x)
    val ctgX = cos(x) / sin(x)

    // Вычисление sqrt(x^2 + 1)
    val sqrtExpr = sqrt(x * x + 1.0)

    // Вычисление sin(sqrt(x^2 + 1))
    val sinSqrt = sin(sqrtExpr)

    // Итоговый результат
    val result = ctgX - sinSqrt

    // Вывод результата
    println("Результат выражения ctg($x) - sin(sqrt($x^2 + 1)) = $result")

    // Для удобства выведем промежуточные значения
    println("ctg($x) = $ctgX")
    println("sin(sqrt(${x * x + 1})) = $sinSqrt")
}