package lotto

fun main() {
    val purchase = Purchase()
    val amount = purchase.getPurchaseAmount()
    val count = purchase.calculateCount(amount)
}
