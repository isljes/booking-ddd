package com.kenik.booking.shared

abstract class AggregateRoot<T> protected constructor(id: T) : DomainEntity<T>(id) {

    private val domainEvents = mutableListOf<DomainEvent>()

    protected fun registerEvent(event: DomainEvent) = domainEvents.add(event)

    fun pullEvents(): List<DomainEvent> = domainEvents.toList().also { domainEvents.clear() }

}