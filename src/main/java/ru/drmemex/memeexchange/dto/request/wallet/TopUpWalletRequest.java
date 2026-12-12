package ru.drmemex.memeexchange.dto.request.wallet;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Запрос на пополнение собственного кошелька.
 *
 * @param requestId идентификатор операции; при повторной отправке используется прежнее значение
 * @param amount количество начисляемых мемкоинов
 */
public record TopUpWalletRequest(

        @NotNull(message = "Идентификатор запроса обязателен")
        UUID requestId,

        @NotNull(message = "Сумма пополнения обязательна")
        @DecimalMin(
                value = "1",
                message = "Сумма пополнения должна быть не меньше 1 мемкоина"
        )
        @DecimalMax(
                value = "1000000",
                message = "Сумма пополнения не должна превышать 1 000 000 мемкоинов"
        )
        @Digits(
                integer = 7,
                fraction = 0,
                message = "Сумма пополнения должна быть целым числом"
        )
        BigDecimal amount
) {
}