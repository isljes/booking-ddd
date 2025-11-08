package com.kenik.booking.context.booking.domain.event

import com.kenik.booking.context.booking.domain.entity.BookingId
import com.kenik.booking.context.booking.domain.value.TimeSlot
import com.kenik.booking.shared.DomainEvent
import com.kenik.booking.shared.Money

sealed class BookingEvent(
    relatedId: BookingId
) : DomainEvent(relatedId = relatedId.toString()) {
    data class BookingConfirmedEvent(
        val bookingId: BookingId,
        val resourcesIds: List<String>,
        val userId: String,
        val timeSlot: TimeSlot,
        val finalPrice: Money,
    ) : BookingEvent(bookingId)

    data class BookingCanceledEvent(
        val bookingId: BookingId,
        val resourcesIds: List<String>,
        val userId: String,
        val timeSlot: TimeSlot
    ) : BookingEvent(bookingId)

    data class BookingPaidEvent(
        val bookingId: BookingId
    ) : BookingEvent(bookingId)
}

