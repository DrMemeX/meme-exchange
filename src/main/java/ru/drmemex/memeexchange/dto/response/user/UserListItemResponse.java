package ru.drmemex.memeexchange.dto.response.user;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Краткие сведения о пользователе в общем списке.
 *
 * @param id идентификатор аккаунта
 * @param login логин пользователя
 * @param createdAt дата и время регистрации
 */
public record UserListItemResponse(
        UUID id,
        String login,
        OffsetDateTime createdAt
) {
}