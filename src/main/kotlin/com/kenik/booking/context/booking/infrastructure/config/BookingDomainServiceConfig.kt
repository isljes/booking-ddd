package com.kenik.booking.context.booking.infrastructure.config

import com.kenik.booking.context.booking.domain.service.BookingPricingService
import com.kenik.booking.context.booking.domain.service.DiscountPolicy
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class BookingDomainServiceConfig {

    @Bean
    fun discountPolicy() = DiscountPolicy()

    @Bean
    fun pricingService(discountPolicy: DiscountPolicy) = BookingPricingService(discountPolicy)
}
