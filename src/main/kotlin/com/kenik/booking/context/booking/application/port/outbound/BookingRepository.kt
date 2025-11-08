package com.kenik.booking.context.booking.application.port.outbound

import com.kenik.booking.context.booking.domain.entity.Booking
import com.kenik.booking.context.booking.domain.entity.BookingId

interface BookingRepository {
    fun save(booking: Booking): Booking
    fun find(bookingId: BookingId): Booking
    fun delete(bookingId: BookingId)
}