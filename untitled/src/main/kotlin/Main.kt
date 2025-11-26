enum class CardType //Определяет перечисление (enum) с именем CardType
{
    MASTERCARD, MAESTRO, VISA, MIR, VK_PAY
}

fun calculateCommission( //Эта функция принимает два аргумента: cardType: CardType = CardType.VK_PAY:  Тип карты/счета.
cardType: CardType = CardType.VK_PAY,
    transferAmount: Double
): Double
{
    return when (cardType)
    {
        CardType.MASTERCARD, CardType.MAESTRO, CardType.VK_PAY -> 0.0
        CardType.VISA, CardType.MIR ->
            {
            val commission = transferAmount * 0.0075 //Рассчитывает комиссию как transferAmount умноженное на 0.0075 (0.75%).  Результат сохраняется в переменной commission.
            if (commission < 35.0) 35.0 else commission
        }
    }
}

fun main() {
    println("VK Pay, 1000 RUB: ${calculateCommission(transferAmount = 1000.0)}")
    println("MasterCard, 5000 RUB: ${calculateCommission(cardType = CardType.MASTERCARD, transferAmount = 5000.0)}")
    println("Visa, 1000 RUB: ${calculateCommission(cardType = CardType.VISA, transferAmount = 1000.0)}")
    println("Mir, 500 RUB: ${calculateCommission(cardType = CardType.MIR, transferAmount = 500.0)}")
}



