package com.kenik.booking.context.booking.application.port.outbound

import com.kenik.booking.context.booking.application.port.outbound.dto.ActualResourceInfo
import com.kenik.booking.context.booking.domain.value.TimeSlot

interface ResourceClient {
    fun requestActualInfo(resourceIds: List<String>, timeSlot: TimeSlot): List<ActualResourceInfo>
}
