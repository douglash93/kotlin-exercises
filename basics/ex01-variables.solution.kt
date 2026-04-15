fun formatUserInfo(name: String, age: Int): String {
    return "My name is $name and I am $age years old"
}

fun main() {
    println(formatUserInfo("Douglas", 30))
    println(formatUserInfo("Ana", 25))
}