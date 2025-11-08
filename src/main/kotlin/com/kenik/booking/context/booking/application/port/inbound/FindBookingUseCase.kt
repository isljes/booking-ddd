package com.kenik.booking.context.booking.application.port.inbound

import com.kenik.booking.context.booking.domain.entity.Booking
import com.kenik.booking.context.booking.domain.entity.BookingId

interface FindBookingUseCase {
    fun findBooking(bookingId: BookingId): Booking
}