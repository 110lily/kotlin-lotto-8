package lotto

import camp.nextstep.edu.missionutils.Console

class Purchase {

    companion object {
        private const val LOTTO_PRICE = 1000
        private const val ERROR_INVALID_AMOUNT = "[ERROR] 구입 금액은 1,000원 단위의 숫자여야 합니다."
    }

    fun getPurchaseAmount(): Int {
        while (true) {
            try {
                println("구입금액을 입력해 주세요.")
                val input = Console.readLine()
                val amount = parseAmount(input)
                validateAmount(amount)
                return amount
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    fun parseAmount(input: String): Int {
        return input.toIntOrNull() ?: throw IllegalArgumentException(ERROR_INVALID_AMOUNT)
    }

    fun validateAmount(amount: Int) {
        if (amount <= 0 || amount % LOTTO_PRICE != 0) {
            throw IllegalArgumentException(ERROR_INVALID_AMOUNT)
        }
    }

    fun calculateCount(amount: Int): Int = amount / LOTTO_PRICE
}