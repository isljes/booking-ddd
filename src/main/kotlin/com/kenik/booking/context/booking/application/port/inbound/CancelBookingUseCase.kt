package com.kenik.booking.context.booking.application.port.inbound

import com.kenik.booking.context.booking.domain.entity.BookingId

interface CancelBookingUseCase {
    fun cancelBooking(bookingId: BookingId)
}