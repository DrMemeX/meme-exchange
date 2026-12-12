package ru.drmemex.memeexchange.dto.request.user;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Запрос на необратимое удаление собственного аккаунта.
 *
 * @param currentPassword текущий пароль для подтверждения удаления
 * @param confirmed явное подтверждение удаления; должно быть равно true
 */
public record DeleteAccountRequest(

        @NotBlank(message = "Текущий пароль обязателен")
        String currentPassword,

        @NotNull(message = "Подтверждение удаления обязательно")
        @AssertTrue(message = "Необходимо подтвердить удаление аккаунта")
        Boolean confirmed
) {
}