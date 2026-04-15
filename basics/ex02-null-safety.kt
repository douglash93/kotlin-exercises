/**
 * Exercise: Null Safety
 * Difficulty: Easy
 * Topic: Null Safety
 *
 * Instructions:
 * - Complete the function below
 * - If text is NOT null:
 *     return its length
 * - If text is null:
 *     return 0
 *
 * Extra:
 * - Use safe call (?.)
 * - Use Elvis operator (?:)
 */

fun getStringLength(text: String?): Int {
    // TODO: implement
}

/**
 * BONUS:
 * - Create a function:
 *   fun printLength(text: String?)
 * - It should print:
 *   - "Length is X" if not null
 *   - "Text is null" if null
 */

fun printLength(text: String?) {
    // TODO: implement
}

fun main() {
    println(getStringLength("Kotlin"))
    println(getStringLength(null))

    printLength("Hello")
    printLength(null)
}