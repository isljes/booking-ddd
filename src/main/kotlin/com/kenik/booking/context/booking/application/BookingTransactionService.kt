package com.kenik.booking.context.booking.application

import com.kenik.booking.context.booking.application.port.outbound.BookingRepository
import com.kenik.booking.context.booking.application.port.outbound.DomainEventPublisher
import com.kenik.booking.context.booking.domain.entity.Booking
import com.kenik.booking.shared.Money
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class BookingTransactionService(
    private val bookingRepository: BookingRepository,
    private val domainEventPublisher: DomainEventPublisher
) {

    fun confirmBookingTransactional(booking: Booking, finalPrice: Money) {
        booking.confirm(finalPrice)
        bookingRepository.save(booking)
        domainEventPublisher.publish(booking.pullEvents())
    }

    fun cancelBookingTransactional(booking: Booking) {
        booking.cancel()
        bookingRepository.save(booking)
        domainEventPublisher.publish(booking.pullEvents())
    }


    fun save(booking: Booking): Booking {
        return bookingRepository.save(booking)
    }
}