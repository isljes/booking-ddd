package com.kenik.booking.context.booking.application

import com.kenik.booking.context.booking.application.port.inbound.CancelBookingUseCase
import com.kenik.booking.context.booking.application.port.inbound.ConfirmBookingUseCase
import com.kenik.booking.context.booking.application.port.inbound.CreateBookingUseCase
import com.kenik.booking.context.booking.application.port.inbound.FindBookingUseCase
import com.kenik.booking.context.booking.application.port.outbound.BookingRepository
import com.kenik.booking.context.booking.application.port.outbound.ResourceClient
import com.kenik.booking.context.booking.domain.entity.Booking
import com.kenik.booking.context.booking.domain.entity.BookingId
import com.kenik.booking.context.booking.domain.service.BookingPricingService
import com.kenik.booking.context.booking.domain.value.BookingItem
import com.kenik.booking.context.booking.domain.value.TimeSlot
import org.springframework.stereotype.Service

@Service
class BookingService(
    private val bookingRepository: BookingRepository,
    private val resourceAvailabilityClient: ResourceClient,
    private val bookingTransactionService: BookingTransactionService,
    private val bookingPricingService: BookingPricingService
) : CreateBookingUseCase, ConfirmBookingUseCase, CancelBookingUseCase, FindBookingUseCase {

    override fun createBooking(userId: String, timeSlot: TimeSlot, bookingItems: List<BookingItem>): Booking {
        val booking = Booking.new(userId, timeSlot)
        bookingItems.forEach { booking.addBookingItem(it) }
        return bookingTransactionService.save(booking)
    }

    override fun confirmBooking(bookingId: BookingId) {
        val booking = bookingRepository.find(bookingId)
        val items = booking.bookingItems
        val actualResourceInfo =
            resourceAvailabilityClient.requestActualInfo(items.map { it.resourceId }, booking.timeSlot)
        val notAvailableItems = actualResourceInfo.filterNot { it.isAvailable }.map { it.resourceId }
        if (notAvailableItems.isNotEmpty())
            throw RuntimeException("Resources with id = ${notAvailableItems.joinToString(", ")} aren't available")
        val finalPrice = bookingPricingService.calculateFinalPrice(booking.bookingItems)
        bookingTransactionService.confirmBookingTransactional(booking, finalPrice)
    }

    override fun cancelBooking(bookingId: BookingId) {
        val booking = bookingRepository.find(bookingId)
        bookingTransactionService.cancelBookingTransactional(booking)
    }

    override fun findBooking(bookingId: BookingId): Booking {
        return bookingRepository.find(bookingId)
    }

}