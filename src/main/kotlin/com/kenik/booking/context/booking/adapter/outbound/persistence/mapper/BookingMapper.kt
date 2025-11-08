package com.kenik.booking.context.booking.adapter.outbound.persistence.mapper

import com.kenik.booking.context.booking.adapter.outbound.persistence.entity.BookingItemPersistenceValue
import com.kenik.booking.context.booking.adapter.outbound.persistence.entity.BookingPersistenceAggregate
import com.kenik.booking.context.booking.domain.entity.Booking
import com.kenik.booking.context.booking.domain.entity.BookingId
import com.kenik.booking.context.booking.domain.value.BookingItem
import com.kenik.booking.context.booking.domain.value.TimeSlot
import com.kenik.booking.shared.Money

fun BookingPersistenceAggregate.toDomain(): Booking {
    return Booking.restore(
        id = BookingId(id),
        userId = userId,
        timeSlot = TimeSlot(startTimeSlot, endTimeSlot),
        status = status,
        items = bookingItems.map { it.toDomain() },
        finalPrice = finalPriceValue?.let { Money(finalPriceValue, currency!!) },
    )
}

fun BookingItemPersistenceValue.toDomain(): BookingItem {
    return BookingItem(
        resourceId = resourceId,
        name = name,
        type = type,
        price = Money(price, currency),
    )
}

fun Booking.toPersistence(): BookingPersistenceAggregate {
    return BookingPersistenceAggregate(
        id = id.toUUID(),
        userId = userId,
        startTimeSlot = timeSlot.start,
        endTimeSlot = timeSlot.end,
        bookingItems = bookingItems.map { it.toPersistence() }.toMutableList(),
        finalPriceValue = finalPrice?.amount,
        currency = finalPrice?.currency,
        status = status,
    )
}

fun BookingItem.toPersistence(): BookingItemPersistenceValue {
    return BookingItemPersistenceValue(
        resourceId = resourceId,
        name = name,
        type = type,
        price = price.amount,
        currency = price.currency,
    )
}