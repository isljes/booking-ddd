package com.kenik.booking.context.booking.adapter.inbound.web.dto.request

import com.kenik.booking.context.booking.domain.value.BookingItem
import com.kenik.booking.context.booking.domain.value.TimeSlot
import com.kenik.booking.shared.Money

data class CreateBookingDto(
    val userId: String,
    val timeSlot: TimeSlot,
    val bookingItems: List<BookingItemDto>?
)

data class BookingItemDto(
    val resourceId: String,
    val name: String,
    val type: String,
    val price: Money
)


fun BookingItemDto.toDomain() : BookingItem {
    return BookingItem(
        resourceId,
        name,
        type,
        price
    )
}