package com.kenik.booking.context.booking.application.port.inbound

import com.kenik.booking.context.booking.domain.entity.Booking
import com.kenik.booking.context.booking.domain.value.BookingItem
import com.kenik.booking.context.booking.domain.value.TimeSlot

interface CreateBookingUseCase {
    fun createBooking(userId: String, timeSlot: TimeSlot, bookingItems: List<BookingItem>): Booking
}