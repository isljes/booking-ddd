package com.kenik.booking.context.booking.adapter.outbound.persistence.repository

import com.kenik.booking.context.booking.adapter.outbound.persistence.entity.BookingPersistenceAggregate
import com.kenik.booking.context.booking.adapter.outbound.persistence.mapper.toDomain
import com.kenik.booking.context.booking.adapter.outbound.persistence.mapper.toPersistence
import com.kenik.booking.context.booking.adapter.outbound.persistence.repository.spring.SpringDataBookingRepository
import com.kenik.booking.context.booking.application.port.outbound.BookingRepository
import com.kenik.booking.context.booking.domain.entity.Booking
import com.kenik.booking.context.booking.domain.entity.BookingId
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional
class BookingRepositoryImpl(
    private val springDataBookingRepository: SpringDataBookingRepository
) : BookingRepository {

    override fun save(booking: Booking): Booking {
        val persistenceBooking = booking.toPersistence()
        val saved = springDataBookingRepository.save(persistenceBooking)
        return saved.toDomain()
    }

    @Transactional(readOnly = true)
    override fun find(bookingId: BookingId): Booking {
        return findById(bookingId.toUUID()).toDomain()
    }

    override fun delete(bookingId: BookingId) {
        return springDataBookingRepository.deleteById(bookingId.toUUID())
    }

    private fun findById(id: UUID): BookingPersistenceAggregate {
        return springDataBookingRepository.findByIdOrNull(id)
            ?: throw NoSuchElementException("Booking with id = $id not found")
    }
}
