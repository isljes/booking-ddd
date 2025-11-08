package com.kenik.booking.context.booking.adapter.outbound.client.resource

import com.kenik.booking.context.booking.application.port.outbound.ResourceClient
import com.kenik.booking.context.booking.application.port.outbound.dto.ActualResourceInfo
import com.kenik.booking.context.booking.domain.value.TimeSlot
import com.kenik.booking.shared.Currency
import org.springframework.stereotype.Service
import java.math.BigDecimal

@Service
class ResourceClientService : ResourceClient {
    override fun requestActualInfo(
        resourceIds: List<String>,
        timeSlot: TimeSlot
    ): List<ActualResourceInfo> {
        return listOf(ActualResourceInfo("stub", "stub", BigDecimal.ZERO, Currency.RUB, true))
    }
}