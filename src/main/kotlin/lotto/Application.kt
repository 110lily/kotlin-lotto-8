package lotto

fun main() {
    val purchase = Purchase()
    val amount = purchase.getPurchaseAmount()
    val count = purchase.calculateCount(amount)
    println("$count 개를 구매했습니다.\n")

    val lottoMachine = LottoMachine()
    val lottos = lottoMachine.generateLottos(count)
    lottos.forEachIndexed { index, lotto ->
        println("로또 ${index + 1}: ${lotto.numbersList}")
    }

    val winningInput = WinningNumberInput()
    val winningNumbers = winningInput.getWinningNumbers()
    val bonusNumber = winningInput.getBonusNumber(winningNumbers)

    println("\n당첨 번호: $winningNumbers")
    println("보너스 번호: $bonusNumber\n")

    val lottoResult = LottoResult()
    val resultMap = lottoResult.calculate(lottos, winningNumbers, bonusNumber)

    println("등수 통계:")
    Rank.entries.filter { it != Rank.NONE }.forEach { rank ->
        val count = resultMap.getOrDefault(rank, 0)
        println("${rank.name}: ${count}개")
    }
}
