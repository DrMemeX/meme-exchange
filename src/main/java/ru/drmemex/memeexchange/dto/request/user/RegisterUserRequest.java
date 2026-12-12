package ru.drmemex.memeexchange.dto.request.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Запрос на регистрацию пользователя.
 *
 * @param login логин создаваемого аккаунта
 * @param email адрес электронной почты пользователя
 * @param password пароль для входа в аккаунт
 */
public record RegisterUserRequest(

        @NotBlank(message = "Логин обязателен")
        @Size(min = 3, max = 30,
                message = "Логин должен содержать от 3 до 30 символов")
        @Pattern(regexp = "[A-Za-z0-9_-]+",
                message = "Логин может содержать только латинские буквы, цифры, дефис и нижнее подчёркивание")
        String login,

        @NotBlank(message = "Email обязателен")
        @Email(message = "Некорректный адрес электронной почты")
        @Pattern(regexp = "\\S+",
                message = "Email не должен содержать пробелы")
        String email,

        @NotBlank(message = "Пароль обязателен")
        @Size(min = 8, max = 64,
                message = "Пароль должен содержать от 8 до 64 символов")
        @Pattern(regexp = "[A-Za-z0-9_-]+",
                message = "Пароль может содержать только латинские буквы, цифры, дефис и нижнее подчёркивание")
        String password
) {
}
