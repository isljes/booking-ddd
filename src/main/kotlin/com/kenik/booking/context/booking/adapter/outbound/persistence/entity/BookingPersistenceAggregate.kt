package com.kenik.booking.context.booking.adapter.outbound.persistence.entity

import com.kenik.booking.context.booking.domain.entity.BookingStatus
import com.kenik.booking.shared.Currency
import org.springframework.data.annotation.Id
import org.springframework.data.annotation.Version
import org.springframework.data.relational.core.mapping.MappedCollection
import org.springframework.data.relational.core.mapping.Table
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

@Table("bookings")
data class BookingPersistenceAggregate(
    @Id val id: UUID,
    val userId: String,
    val startTimeSlot: LocalDateTime,
    val endTimeSlot: LocalDateTime,
    @MappedCollection(idColumn = "booking_id", keyColumn = "id")
    val bookingItems: MutableList<BookingItemPersistenceValue>,
    val finalPriceValue: BigDecimal?,
    val currency: Currency?,
    val status: BookingStatus,
    @Version val version: Long? = null
)

@Table("booking_items")
data class BookingItemPersistenceValue(
    @Id val id: UUID = UUID.randomUUID(),
    val resourceId: String,
    val name: String,
    val type: String,
    val price: BigDecimal,
    val currency: Currency
)