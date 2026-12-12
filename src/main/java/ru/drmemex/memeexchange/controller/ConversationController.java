package ru.drmemex.memeexchange.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.request.conversation.CreateConversationRequest;
import ru.drmemex.memeexchange.dto.response.conversation.ConversationResponse;

import java.util.List;
import java.util.UUID;

/**
 * API создания и просмотра личных диалогов.
 */
@RequestMapping("/api/v1/conversations")
public interface ConversationController {

    /**
     * Создаёт диалог с другим активным пользователем
     * или возвращает существующий диалог с ним.
     *
     * @param request данные собеседника
     * @return HTTP-ответ со сведениями о новом или существующем диалоге
     */
    @PostMapping
    ResponseEntity<ConversationResponse> createConversation(
            @Valid
            @RequestBody
            CreateConversationRequest request
    );

    /**
     * Возвращает список личных диалогов текущего пользователя.
     *
     * @return список диалогов
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<ConversationResponse> getOwnConversations();

    /**
     * Возвращает сведения о диалоге, участником которого является текущий пользователь.
     *
     * @param conversationId идентификатор диалога
     * @return сведения о диалоге
     */
    @GetMapping("/{conversationId}")
    @ResponseStatus(HttpStatus.OK)
    ConversationResponse getConversation(
            @PathVariable
            UUID conversationId
    );
}