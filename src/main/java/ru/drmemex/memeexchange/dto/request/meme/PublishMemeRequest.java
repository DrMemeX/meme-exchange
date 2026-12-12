package ru.drmemex.memeexchange.dto.request.meme;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

/**
 * Запрос на публикацию мема.
 *
 * @param title название мема
 * @param image файл изображения мема
 */
public record PublishMemeRequest(

        @NotBlank(message = "Название обязательно")
        @Size(max = 100, message = "Название должно содержать не более 100 символов")
        String title,

        @NotNull(message = "Изображение обязательно")
        MultipartFile image
) {
    public PublishMemeRequest {
        if (title != null) {
            title = title.strip();
        }
    }
}