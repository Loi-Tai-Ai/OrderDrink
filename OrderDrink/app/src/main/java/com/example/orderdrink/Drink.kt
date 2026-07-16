package com.example.orderdrink

data class Drink(
    val id: Int,
    val name: String,
    val price: Int,
    val emoji: String
)

val sampleDrinks = listOf(
    Drink(1, "Trà sữa trân châu", 35000, "🧋"),
    Drink(2, "Cà phê sữa đá", 25000, "☕"),
    Drink(3, "Trà đào cam sả", 30000, "🍑"),
    Drink(4, "Nước cam ép", 28000, "🍊"),
    Drink(5, "Trà chanh", 20000, "🍋"),
    Drink(6, "Sinh tố bơ", 32000, "🥑"),
    Drink(7, "Matcha latte", 33000, "🍵"),
    Drink(8, "Trà vải", 27000, "🌸")
)

fun formatPrice(price: Int): String {
    val formatted = price.toString().reversed().chunked(3).joinToString(".").reversed()
    return "${formatted}đ"
}
