package com.kenik.booking.context.booking.domain.value

import com.kenik.booking.shared.DomainValueObject
import com.kenik.booking.shared.Money

data class BookingItem(
    val resourceId: String,
    val name: String,
    val type: String,
    val price: Money
) : DomainValueObject