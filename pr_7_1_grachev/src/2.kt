import kotlin.math.abs
import kotlin.math.sqrt

fun main()
{
    println("введите коэфицент A:")
    val A = readLine()?.toDoubleOrNull() ?: return

    println("введите коэфицент B:")
    val B = readLine()?.toDoubleOrNull() ?: return

    println("введите коэфицент C:")
    val C = readLine()?.toDoubleOrNull() ?: return

    println("Введите координату p точки:")
    val p = readLine()?.toDoubleOrNull() ?: return

    println("Введите координату q точки:")
    val q = readLine()?.toDoubleOrNull() ?: return

    if (A == 0.0 && B == 0.0)
    {
        println("Ошибка: A и B не могут быть оба равны нулю")
        return
    }

    val numerator = abs(A * p + B * q + C)

    val denominator = sqrt(A * A + B * B)

    val distance = numerator / denominator

    println("Расстояние от точки ($p, $q) до прямой $A x + $B y + $C = 0 равно: $distance")

}