package ru.drmemex.memeexchange.dto.response.user;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Публичный профиль пользователя.
 *
 * @param id идентификатор аккаунта
 * @param login логин пользователя
 * @param about текст «О себе»
 * @param createdAt дата и время регистрации
 */
public record PublicUserResponse(
        UUID id,
        String login,
        String about,
        OffsetDateTime createdAt
) {
}