package ru.drmemex.memeexchange.dto.response.walletoperation;

import ru.drmemex.memeexchange.enums.WalletOperationDirection;
import ru.drmemex.memeexchange.enums.WalletOperationType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Запись истории операций кошелька.
 *
 * @param id идентификатор операции
 * @param type основание операции
 * @param direction направление изменения баланса
 * @param amount положительная сумма операции в мемкоинах
 * @param tradeId идентификатор связанной сделки, если она есть
 * @param memeId идентификатор мема для операции по сделке
 * @param memeTitle название мема для операции по сделке
 * @param counterpartyId идентификатор другого участника сделки
 * @param counterpartyLogin отображаемое имя другого участника сделки
 * @param deletedAccountId идентификатор удаляемого аккаунта при перечислении его остатка в фонд
 * @param occurredAt дата и время выполнения операции
 */
public record WalletOperationResponse(
        UUID id,
        WalletOperationType type,
        WalletOperationDirection direction,
        BigDecimal amount,
        UUID tradeId,
        UUID memeId,
        String memeTitle,
        UUID counterpartyId,
        String counterpartyLogin,
        UUID deletedAccountId,
        OffsetDateTime occurredAt
) {
}