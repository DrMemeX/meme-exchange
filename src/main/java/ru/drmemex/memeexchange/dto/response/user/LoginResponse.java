package ru.drmemex.memeexchange.dto.response.user;

import java.time.OffsetDateTime;

/**
 * Результат успешного входа в аккаунт.
 *
 * @param accessToken токен доступа к защищённым операциям
 * @param expiresAt дата и время окончания действия токена
 */
public record LoginResponse(
        String accessToken,
        OffsetDateTime expiresAt
) {
}