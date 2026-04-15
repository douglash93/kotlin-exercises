fun getStringLength(text: String?): Int {
    return text?.length ?: 0
}

fun printLength(text: String?) {
    val length = text?.length

    if (length != null) {
        println("Length is $length")
    } else {
        println("Text is null")
    }
}

fun main() {
    println(getStringLength("Kotlin"))
    println(getStringLength(null))

    printLength("Hello")
    printLength(null)
}