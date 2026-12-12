package ru.drmemex.memeexchange.dto.response.wallet;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Результат успешного пополнения кошелька.
 *
 * @param operationId идентификатор операции пополнения
 * @param amount количество начисленных мемкоинов
 * @param balance баланс кошелька после пополнения
 * @param occurredAt дата и время выполнения пополнения
 */
public record TopUpWalletResponse(
        UUID operationId,
        BigDecimal amount,
        BigDecimal balance,
        OffsetDateTime occurredAt
) {
}