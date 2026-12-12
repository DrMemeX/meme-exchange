package ru.drmemex.memeexchange.dto.request.meme;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Запрос на блокировку мема администратором.
 *
 * @param reason причина блокировки
 */
public record BlockMemeRequest(

        @NotBlank(message = "Причина блокировки обязательна")
        @Size(max = 500, message = "Причина блокировки должна содержать не более 500 символов")
        String reason
) {
    public BlockMemeRequest {
        if (reason != null) {
            reason = reason.strip();
        }
    }
}