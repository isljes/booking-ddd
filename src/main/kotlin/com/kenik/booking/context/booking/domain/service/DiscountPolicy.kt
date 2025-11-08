package com.kenik.booking.context.booking.domain.service

import com.kenik.booking.context.booking.domain.value.BookingItem
import com.kenik.booking.shared.Currency
import com.kenik.booking.shared.DomainService
import com.kenik.booking.shared.Money
import kotlin.math.min


class DiscountPolicy : DomainService {

    fun calculateDiscount(items: List<BookingItem>): Money {
        val totalPrice = items.fold(Money.of(0, Currency.RUB)) { acc, item -> acc + item.price }
        val discountPercent = min(items.size * 0.02, 0.2)
        return totalPrice * discountPercent
    }
}