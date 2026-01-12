fun main() {
    println(agoToText(59))
}

fun agoToText(absenceTimeInSeconds: Int) :String {
    return when  {
        absenceTimeInSeconds < 60 -> "был(а) только что"
        absenceTimeInSeconds < 60*60 -> postfixMinutes(absenceTimeInSeconds)
        absenceTimeInSeconds < 24*60*60 -> postfixHours(absenceTimeInSeconds)
        absenceTimeInSeconds < 2*24*60*60 -> "был(а) вчера"
        absenceTimeInSeconds < 3*24*60*60 -> "был(а) позавчера"
        else -> "был(а) давно"
    }
}

fun postfixMinutes(absenceTimeInSeconds: Int) : String{
    val absenceTimeInMinutes = absenceTimeInSeconds / 60
    val postfix = when {
        absenceTimeInMinutes in (11..14) -> ""
        absenceTimeInMinutes % 10 == 1 -> "у"
        absenceTimeInMinutes % 10 in (2..4) -> "ы"
        else -> ""
    }
    return "$absenceTimeInMinutes минут$postfix назад"
}

fun postfixHours (absenceTimeInSeconds: Int) : String{
    val absenceTimeInHours = absenceTimeInSeconds / 3600
    val postfix = when (absenceTimeInHours){
        1, 21 -> ""
        2, 3, 4, 22, 23, 24 -> "а"
        else -> "ов"
    }
    return "$absenceTimeInHours час$postfix назад"
}