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

@RequestMapping("/api/v1/conversations")
public interface ConversationController {

    @PostMapping
    ResponseEntity<ConversationResponse> createConversation(
            @Valid
            @RequestBody
            CreateConversationRequest request
    );

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<ConversationResponse> getOwnConversations();

    @GetMapping("/{conversationId}")
    @ResponseStatus(HttpStatus.OK)
    ConversationResponse getConversation(
            @PathVariable
            UUID conversationId
    );
}