package ru.drmemex.memeexchange.dto.response.user;

import java.util.UUID;

/**
 * Результат успешной регистрации пользователя.
 *
 * @param id идентификатор созданного аккаунта
 * @param login логин созданного аккаунта
 */
public record RegistrationResponse(
        UUID id,
        String login
) {
}
