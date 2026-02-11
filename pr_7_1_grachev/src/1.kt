fun main()
{
    println("Введите номер N (больший номер):")
    val N = readLine()?.toIntOrNull()?: return
    println("Ввндите значение челена с номером N:")
    val aN = readLine()?.toDoubleOrNull()?: return

    println("Введите номер M (меньший номер):")
    val M = readLine()?.toDoubleOrNull() ?: return
    println("введите значение челена с номером M:")
    val aM = readLine()?.toDoubleOrNull() ?: return

    if (M >= N)
    {
        println("Ошибка: M должно быть менбше N")
        return
    }

    val d = (aN - aM) / (N - M)

    val a1 = aM - (M - 1) * d

    val nTerms = N - M + 1
    val sum = (nTerms * (2 * aM + (nTerms - 1) * d)) / 2

    println("Сумма челенов с номерами от $M до $N: $sum")
}