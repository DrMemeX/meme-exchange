package ru.drmemex.memeexchange.dto.response.user;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Собственный профиль текущего аккаунта.
 *
 * @param id идентификатор аккаунта
 * @param login логин аккаунта
 * @param email адрес электронной почты
 * @param about текст «О себе»
 * @param createdAt дата и время регистрации
 * @param balance баланс личного кошелька или фонда площадки;
 *                для обычного администратора — {@code null}
 */
public record OwnProfileResponse(
        UUID id,
        String login,
        String email,
        String about,
        OffsetDateTime createdAt,
        BigDecimal balance
) {
}