package ru.drmemex.memeexchange.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.request.message.SendMessageRequest;
import ru.drmemex.memeexchange.dto.response.common.ListResponse;
import ru.drmemex.memeexchange.dto.response.message.MessageResponse;

import java.util.UUID;

/**
 * API отправки и просмотра сообщений в личных диалогах.
 */
@RequestMapping("/api/v1/conversations/{conversationId}/messages")
public interface MessageController {

    /**
     * Отправляет сообщение в диалог текущего пользователя.
     * Отправка доступна, если оба участника активны.
     *
     * @param conversationId идентификатор диалога
     * @param request текст отправляемого сообщения
     * @return сведения об отправленном сообщении
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    MessageResponse sendMessage(
            @PathVariable
            UUID conversationId,

            @Valid
            @RequestBody
            SendMessageRequest request
    );

    /**
     * Возвращает страницу сообщений диалога текущего пользователя.
     * Сообщения упорядочены от ранних к поздним.
     *
     * @param conversationId идентификатор диалога
     * @param text текст или его часть без учёта регистра; {@code null} — без поиска
     * @param page номер страницы, начиная с нуля
     * @return страница сообщений диалога
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    ListResponse<MessageResponse> getMessages(
            @PathVariable
            UUID conversationId,

            @RequestParam(name = "text", required = false)
            String text,

            @RequestParam(name = "page", defaultValue = "0")
            @Min(value = 0, message = "Номер страницы не может быть отрицательным")
            int page
    );
}