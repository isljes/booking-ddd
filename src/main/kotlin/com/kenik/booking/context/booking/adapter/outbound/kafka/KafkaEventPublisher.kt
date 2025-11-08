package com.kenik.booking.context.booking.adapter.outbound.kafka

import com.kenik.booking.context.booking.application.port.outbound.DomainEventPublisher
import com.kenik.booking.shared.DomainEvent
import org.springframework.stereotype.Service

@Service
class KafkaEventPublisher : DomainEventPublisher {

    override fun publish(events: List<DomainEvent>) {
        events.forEachIndexed { index, event -> println("Event $index sent") }
    }

}
