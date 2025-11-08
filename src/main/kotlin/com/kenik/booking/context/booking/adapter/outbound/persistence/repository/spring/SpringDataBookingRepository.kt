package com.kenik.booking.context.booking.adapter.outbound.persistence.repository.spring

import com.kenik.booking.context.booking.adapter.outbound.persistence.entity.BookingPersistenceAggregate
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface SpringDataBookingRepository : CrudRepository<BookingPersistenceAggregate, UUID>