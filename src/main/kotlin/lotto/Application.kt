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

    println("\n로또별 결과 확인:")
    lottos.forEachIndexed { index, lotto ->
        val matchCount = lotto.countMatch(winningNumbers)
        val bonusMatch = lotto.hasBonus(bonusNumber)
        println("로또 ${index + 1}: $matchCount 개 번호 일치, 보너스 포함: $bonusMatch")
    }
}
