package com.kenik.booking.context.booking.domain.service

import com.kenik.booking.context.booking.domain.value.BookingItem
import com.kenik.booking.shared.DomainService
import com.kenik.booking.shared.Money

class BookingPricingService(
    private val discountPolicy: DiscountPolicy
) : DomainService {

    fun calculateFinalPrice(bookingItems: List<BookingItem>): Money {
        val currency = bookingItems[0].price.currency
        val commonPrice = bookingItems.fold(Money.of(0, currency)) { acc, item -> acc + item.price }
        val discount = discountPolicy.calculateDiscount(bookingItems)
        return commonPrice - discount
    }

}