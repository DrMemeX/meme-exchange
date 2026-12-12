package ru.drmemex.memeexchange.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Запрос на изменение логина текущего аккаунта.
 *
 * @param login новый логин
 */
public record ChangeLoginRequest(

        @NotBlank(message = "Логин обязателен")
        @Size(min = 3, max = 30,
                message = "Логин должен содержать от 3 до 30 символов")
        @Pattern(regexp = "[A-Za-z0-9_-]+",
                message = "Логин может содержать только латинские буквы, цифры, дефис и нижнее подчёркивание")
        String login
) {
}