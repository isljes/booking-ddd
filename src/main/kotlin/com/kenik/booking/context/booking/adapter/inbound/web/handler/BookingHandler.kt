package com.kenik.booking.context.booking.adapter.inbound.web.handler

import com.kenik.booking.context.booking.adapter.inbound.web.dto.request.CreateBookingDto
import com.kenik.booking.context.booking.adapter.inbound.web.dto.request.toDomain
import com.kenik.booking.context.booking.application.port.inbound.CancelBookingUseCase
import com.kenik.booking.context.booking.application.port.inbound.ConfirmBookingUseCase
import com.kenik.booking.context.booking.application.port.inbound.CreateBookingUseCase
import com.kenik.booking.context.booking.application.port.inbound.FindBookingUseCase
import com.kenik.booking.context.booking.domain.entity.BookingId
import org.springframework.stereotype.Component
import org.springframework.web.servlet.function.ServerRequest
import org.springframework.web.servlet.function.ServerResponse
import org.springframework.web.servlet.function.body

@Component
class BookingHandler(
    private val createBookingUseCase: CreateBookingUseCase,
    private val confirmBookingUseCase: ConfirmBookingUseCase,
    private val cancelBookingUseCase: CancelBookingUseCase,
    private val findBookingUseCase: FindBookingUseCase,
) {


    fun create(request: ServerRequest): ServerResponse {
        val body = request.body<CreateBookingDto>()
        val bookingItems = body.bookingItems?.map { it.toDomain() } ?: emptyList()
        val createBookingResult = createBookingUseCase.createBooking(body.userId, body.timeSlot, bookingItems)
        return ServerResponse.ok().body(createBookingResult)
    }

    fun confirm(request: ServerRequest): ServerResponse {
        val bookingId = request.pathVariable("id")
        confirmBookingUseCase.confirmBooking(BookingId.from(bookingId))
        return ServerResponse.ok().build()
    }

    fun cancel(request: ServerRequest): ServerResponse {
        val bookingId = request.pathVariable("id")
        cancelBookingUseCase.cancelBooking(BookingId.from(bookingId))
        return ServerResponse.ok().build()
    }

    fun find(serverRequest: ServerRequest): ServerResponse {
        val bookingId = serverRequest.pathVariable("id")
        val booking = findBookingUseCase.findBooking(BookingId.from(bookingId))
        return ServerResponse.ok().body(booking)
    }
}