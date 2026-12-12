package ru.drmemex.memeexchange.dto.request.trade;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Запрос на покупку мема по действующему предложению.
 *
 * @param requestId идентификатор операции; при повторной отправке используется прежнее значение
 * @param listingId идентификатор предложения о продаже
 * @param memeId идентификатор приобретаемого мема
 * @param confirmedPrice цена, подтверждённая покупателем
 */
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