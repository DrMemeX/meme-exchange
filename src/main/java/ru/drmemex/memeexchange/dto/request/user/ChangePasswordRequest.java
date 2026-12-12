package ru.drmemex.memeexchange.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Запрос на изменение пароля текущего аккаунта.
 *
 * @param currentPassword текущий пароль для подтверждения смены
 * @param newPassword новый пароль
 */
public record ChangePasswordRequest(

        @NotBlank(message = "Текущий пароль обязателен")
        String currentPassword,

        @NotBlank(message = "Новый пароль обязателен")
        @Size(min = 8, max = 64,
                message = "Пароль должен содержать от 8 до 64 символов")
        @Pattern(regexp = "[A-Za-z0-9_-]+",
                message = "Пароль может содержать только латинские буквы, цифры, дефис и нижнее подчёркивание")
        String newPassword
) {
}