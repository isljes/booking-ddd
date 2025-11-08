package com.kenik.booking.context.booking.application.port.inbound

import com.kenik.booking.context.booking.domain.entity.BookingId

interface ConfirmBookingUseCase {
    fun confirmBooking(bookingId: BookingId)
}