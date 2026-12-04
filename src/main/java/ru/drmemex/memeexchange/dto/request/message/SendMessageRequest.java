package ru.drmemex.memeexchange.dto.request.message;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SendMessageRequest(

        @NotBlank(message = "Текст сообщения обязателен")
        @Size(
                max = 2000,
                message = "Сообщение должно содержать не более 2000 символов"
        )
        String text
) {
    public SendMessageRequest {
        if (text != null) {
            text = text.strip();
        }
    }
}