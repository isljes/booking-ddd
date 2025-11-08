package com.kenik.booking.context.booking.domain.value

import com.kenik.booking.shared.DomainValueObject
import java.time.LocalDateTime

data class TimeSlot(
    val start: LocalDateTime,
    val end: LocalDateTime
) : DomainValueObject {

    init {
        require(start.isAfter(LocalDateTime.now()))
        require(start.isBefore(end))
    }

}
