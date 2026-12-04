package ru.drmemex.memeexchange.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.UUID;

@RequestMapping("/api/v1/memes")
public interface LikeController {

    @PutMapping("/{memeId}/like")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void likeMeme(
            @PathVariable
            UUID memeId
    );

    @DeleteMapping("/{memeId}/like")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void unlikeMeme(
            @PathVariable
            UUID memeId
    );
}