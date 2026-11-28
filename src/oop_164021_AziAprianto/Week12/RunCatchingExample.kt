package oop_164021_AziAprianto.Week12

fun main() {
    println("=== TEST RUNCATCHING ===")
    val result: Result<Int> = runCatching {
        "42X".toInt()
    }
    println("Result: $result")
}