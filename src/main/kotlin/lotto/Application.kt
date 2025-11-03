package lotto

fun main() {
    val purchase = Purchase()
    val amount = purchase.getPurchaseAmount()
    val count = purchase.calculateCount(amount)
    println("$count 개를 구매했습니다.\n")

    val lottoMachine = LottoMachine()
    val lottos = lottoMachine.generateLottos(count)
    lottos.forEachIndexed { index, lotto ->
        println("로또 ${index + 1}: ${lotto.numbersList.sorted()}")
    }

    val winningInput = WinningNumberInput()
    val winningNumbers = winningInput.getWinningNumbers()
    val bonusNumber = winningInput.getBonusNumber(winningNumbers)

    println("\n당첨 번호: ${winningNumbers.sorted()}")
    println("보너스 번호: $bonusNumber\n")

    val lottoResult = LottoResult()
    val resultMap = lottoResult.calculate(lottos, winningNumbers, bonusNumber)

    println("당첨 통계:")
    Rank.entries.filter { it != Rank.NONE }.forEach { rank ->
        val countByRank = resultMap.getOrDefault(rank, 0)
        println("${rank.name}: ${countByRank}개 (${rank.prize}원)")
    }

    val totalPrize = resultMap.entries.sumOf { (rank, countByRank) -> rank.prize * countByRank }
    val totalSpent = count * 1000
    val yield = totalPrize.toDouble() / totalSpent * 100

    println("\n총 수익률은 ${"%.1f".format(yield)}%입니다.")
}
