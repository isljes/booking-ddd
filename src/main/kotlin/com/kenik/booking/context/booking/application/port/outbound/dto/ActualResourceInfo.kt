package com.kenik.booking.context.booking.application.port.outbound.dto

import com.kenik.booking.shared.Currency
import java.math.BigDecimal

data class ActualResourceInfo(
    val resourceId: String,
    val name: String,
    val price: BigDecimal,
    val currency: Currency,
    val isAvailable: Boolean
)
