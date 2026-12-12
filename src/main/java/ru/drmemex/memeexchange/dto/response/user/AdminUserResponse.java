package ru.drmemex.memeexchange.dto.response.user;

import java.time.OffsetDateTime;
import java.util.UUID;

import ru.drmemex.memeexchange.enums.UserRole;
import ru.drmemex.memeexchange.enums.UserStatus;

/**
 * Данные аккаунта для административного просмотра.
 *
 * @param id идентификатор аккаунта
 * @param login логин аккаунта
 * @param role роль аккаунта
 * @param status текущее состояние аккаунта
 * @param blockReason причина блокировки, если аккаунт заблокирован
 * @param createdAt дата и время регистрации
 */
public record AdminUserResponse(
        UUID id,
        String login,
        UserRole role,
        UserStatus status,
        String blockReason,
        OffsetDateTime createdAt
) {
}