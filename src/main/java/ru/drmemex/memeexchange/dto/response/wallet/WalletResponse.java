package ru.drmemex.memeexchange.dto.response.wallet;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Сведения о личном кошельке или фонде площадки.
 *
 * @param ownerId идентификатор аккаунта владельца кошелька
 * @param balance текущий баланс в мемкоинах
 */
public record WalletResponse(
        UUID ownerId,
        BigDecimal balance
) {
}