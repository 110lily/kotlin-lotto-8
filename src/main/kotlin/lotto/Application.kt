package lotto

fun main() {
    val purchase = Purchase()
    val amount = purchase.getPurchaseAmount()
    val count = purchase.calculateCount(amount)
    println("$count 개를 구매했습니다.")

    val lottoMachine = LottoMachine()
    val lottos = lottoMachine.generateLottos(count)
    lottos.forEach { println(it.numbersList) }

    val winningInput = WinningNumberInput()
    val winningNumbers = winningInput.getWinningNumbers()
    val bonusNumber = winningInput.getBonusNumber(winningNumbers)

    println("당첨 번호: $winningNumbers")
    println("보너스 번호: $bonusNumber")
}
