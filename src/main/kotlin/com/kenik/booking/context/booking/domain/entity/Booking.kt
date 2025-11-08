package com.kenik.booking.context.booking.domain.entity

import com.kenik.booking.context.booking.domain.event.BookingEventFactory
import com.kenik.booking.context.booking.domain.value.BookingItem
import com.kenik.booking.context.booking.domain.value.TimeSlot
import com.kenik.booking.shared.AggregateRoot
import com.kenik.booking.shared.Money
import java.time.LocalDateTime
import java.util.*

enum class BookingStatus { DRAFT, CONFIRMED, PAID, CANCELLED }

data class BookingId(private val value: UUID = UUID.randomUUID()) {
    fun toUUID() = value

    companion object {
        fun from(bookingId: String) = BookingId(UUID.fromString(bookingId))
    }
}

class Booking private constructor(
    id: BookingId = BookingId(),
    val userId: String,
    val timeSlot: TimeSlot,
) : AggregateRoot<BookingId>(id) {

    private val _bookingItems: MutableList<BookingItem> = mutableListOf()

    val bookingItems: List<BookingItem>
        get() = _bookingItems.toList()

    var finalPrice: Money? = null
        private set

    var status: BookingStatus = BookingStatus.DRAFT
        private set

    fun cancel() {
        check(timeSlot.start > LocalDateTime.now()) { "Cannot cancel booking that has already started" }
        check(status != BookingStatus.CANCELLED) { "Booking already cancelled" }
        check(status != BookingStatus.PAID) { "Cannot cancel paid booking" }
        status = BookingStatus.CANCELLED
        registerEvent(BookingEventFactory.bookingCanceled(this))
    }

    fun confirm(finalPrice: Money) {
        check(status == BookingStatus.DRAFT) { "Booking must be in DRAFT status" }
        check(bookingItems.isNotEmpty()) { "Booking must contain at least one item" }
        this.finalPrice = finalPrice
        status = BookingStatus.CONFIRMED
        registerEvent(BookingEventFactory.bookingConfirmed(this))
    }

    fun pay() {
        check(status == BookingStatus.CONFIRMED) { "Booking must be in CONFIRMED status" }
        status = BookingStatus.PAID
        registerEvent(BookingEventFactory.bookingPaid(this))
    }

    fun addBookingItem(bookingItem: BookingItem) {
        check(status == BookingStatus.DRAFT) { "Cannot modify Booking. Status must be DRAFT" }
        _bookingItems.add(bookingItem)
    }

    fun deleteBookingItem(resourceId: String) {
        check(status == BookingStatus.DRAFT) { "Cannot modify Booking. Status must be DRAFT" }
        _bookingItems.removeIf { it.resourceId == resourceId }
    }

    companion object {
        fun new(
            userId: String,
            timeSlot: TimeSlot,
        ): Booking = Booking(
            userId = userId, timeSlot = timeSlot
        )

        fun restore(
            id: BookingId,
            userId: String,
            timeSlot: TimeSlot,
            status: BookingStatus,
            items: List<BookingItem>,
            finalPrice: Money?
        ): Booking = Booking(
            id, userId, timeSlot
        ).apply {
            this._bookingItems.addAll(items)
            this.finalPrice = finalPrice
            this.status = status
        }
    }
}