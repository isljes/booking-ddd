package com.kenik.booking.context.booking.adapter.inbound.web

import com.kenik.booking.context.booking.adapter.inbound.web.handler.BookingHandler
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.function.router

@Configuration
class BookingRouter(
    private val bookingHandler: BookingHandler
) {

    @Bean
    fun taskRoutes() = router {
        POST("/booking",bookingHandler::create)
        PATCH("/booking/{id}/confirm", bookingHandler::confirm)
        PATCH("/booking/{id}/cancel", bookingHandler::cancel)
        GET("/booking/{id}", bookingHandler::find)
    }

}