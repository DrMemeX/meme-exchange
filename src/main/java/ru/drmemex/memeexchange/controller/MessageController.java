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

@RequestMapping("/api/v1/conversations/{conversationId}/messages")
public interface MessageController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    MessageResponse sendMessage(
            @PathVariable
            UUID conversationId,

            @Valid
            @RequestBody
            SendMessageRequest request
    );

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