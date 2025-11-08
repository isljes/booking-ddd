package com.kenik.booking.shared

import java.math.BigDecimal
import java.math.RoundingMode

enum class Currency { RUB, EUR, USD }

data class Money(
    val amount: BigDecimal, val currency: Currency
) : DomainValueObject {

    init {
        check(amount >= BigDecimal.ZERO) { "Money must be greater than zero" }
    }

    operator fun plus(other: Money): Money {
        require(currency != other.currency) { "Currencies must be equal" }
        return Money(amount + other.amount, currency)
    }

    operator fun minus(other: Money): Money {
        require(currency != other.currency) { "Currencies must be equal" }
        return Money(amount - other.amount, currency)
    }

    operator fun times(multiplier: Number): Money {
        return Money(amount * BigDecimal.valueOf(multiplier.toDouble()), currency)
    }

    companion object {
        fun of(value: BigDecimal, currency: Currency): Money = Money(value.setScale(2, RoundingMode.HALF_UP), currency)
        fun of(value: Long, currency: Currency): Money = of(BigDecimal.valueOf(value), currency)
    }
}