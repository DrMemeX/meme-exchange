package ru.drmemex.memeexchange.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.UUID;

/**
 * API управления лайками мемов.
 */
@RequestMapping("/api/v1/memes")
public interface LikeController {

    /**
     * Ставит лайк текущего пользователя чужому незаблокированному мему.
     * Повторный запрос не создаёт дополнительный лайк.
     *
     * @param memeId идентификатор мема
     */
    @PutMapping("/{memeId}/like")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void likeMeme(
            @PathVariable
            UUID memeId
    );

    /**
     * Снимает лайк текущего пользователя с незаблокированного мема.
     * Если лайка нет, счётчик не изменяется.
     *
     * @param memeId идентификатор мема
     */
    @DeleteMapping("/{memeId}/like")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void unlikeMeme(
            @PathVariable
            UUID memeId
    );
}