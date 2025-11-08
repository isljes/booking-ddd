package com.kenik.booking.context.booking.domain.event

import com.kenik.booking.context.booking.domain.entity.Booking


object BookingEventFactory {

    fun bookingConfirmed(booking: Booking): BookingEvent.BookingConfirmedEvent {
        return BookingEvent.BookingConfirmedEvent(
            bookingId = booking.id,
            resourcesIds = booking.bookingItems.map { it.resourceId },
            userId = booking.userId,
            timeSlot = booking.timeSlot,
            finalPrice = booking.finalPrice!!
        )
    }

    fun bookingCanceled(booking: Booking): BookingEvent.BookingCanceledEvent {
        return BookingEvent.BookingCanceledEvent(
            bookingId = booking.id,
            resourcesIds = booking.bookingItems.map { it.resourceId },
            userId = booking.userId,
            timeSlot = booking.timeSlot
        )
    }

    fun bookingPaid(booking: Booking): BookingEvent.BookingPaidEvent {
        return BookingEvent.BookingPaidEvent(
            bookingId = booking.id
        )
    }
}