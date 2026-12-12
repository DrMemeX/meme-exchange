package ru.drmemex.memeexchange.dto.request.user;

import jakarta.validation.constraints.NotBlank;

/**
 * Запрос на вход в аккаунт.
 *
 * @param login логин аккаунта
 * @param password пароль аккаунта
 */
public record LoginRequest(

        @NotBlank(message = "Логин обязателен")
        String login,

        @NotBlank(message = "Пароль обязателен")
        String password
) {
}