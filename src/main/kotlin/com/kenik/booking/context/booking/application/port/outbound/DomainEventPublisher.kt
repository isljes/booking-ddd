package com.kenik.booking.context.booking.application.port.outbound

import com.kenik.booking.shared.DomainEvent

interface DomainEventPublisher {
    fun publish(events: List<DomainEvent>)
}