package ru.drmemex.memeexchange.dto.request.trade;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record BuyMemeRequest(

        @NotNull(message = "Идентификатор запроса обязателен")
        UUID requestId,

        @NotNull(message = "Идентификатор предложения обязателен")
        UUID listingId,

        @NotNull(message = "Идентификатор мема обязателен")
        UUID memeId,

        @NotNull(message = "Подтверждённая цена обязательна")
        @Positive(message = "Подтверждённая цена должна быть больше нуля")
        BigDecimal confirmedPrice
) {
}