package ru.drmemex.memeexchange.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Запрос на блокировку аккаунта администратором в пределах его полномочий.
 *
 * @param reason причина блокировки; пробельные символы по краям удаляются
 */
public record BlockUserRequest(

        @NotBlank(message = "Причина блокировки обязательна")
        @Size(min = 1, max = 500,
                message = "Причина блокировки должна содержать от 1 до 500 символов")
        String reason

) {
    public BlockUserRequest {
        if (reason != null) {
            reason = reason.strip();
        }
    }
}