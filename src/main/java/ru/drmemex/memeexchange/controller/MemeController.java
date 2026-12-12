package ru.drmemex.memeexchange.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.request.meme.BlockMemeRequest;
import ru.drmemex.memeexchange.dto.request.meme.PublishMemeRequest;
import ru.drmemex.memeexchange.dto.response.common.ListResponse;
import ru.drmemex.memeexchange.dto.response.meme.CollectionMemeResponse;
import ru.drmemex.memeexchange.dto.response.meme.MemeResponse;
import ru.drmemex.memeexchange.dto.response.meme.ModerationMemeResponse;
import ru.drmemex.memeexchange.dto.response.meme.PublishMemeResponse;
import ru.drmemex.memeexchange.enums.MemeSort;

import java.util.List;
import java.util.UUID;

/**
 * API публикации, просмотра и модерации мемов, а также просмотра коллекций.
 */
@RequestMapping("/api/v1/memes")
public interface MemeController {

    /**
     * Публикует мем, назначая текущего пользователя его первым владельцем.
     *
     * @param request название и изображение мема
     * @return сведения об опубликованном меме
     */
    @PostMapping(
            value = "/publish",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @ResponseStatus(HttpStatus.CREATED)
    PublishMemeResponse publish(
            @Valid
            @ModelAttribute
            PublishMemeRequest request
    );

    /**
     * Возвращает страницу общей ленты с поиском, фильтрацией и сортировкой.
     *
     * @param title название или его часть без учёта регистра; {@code null} — без поиска
     * @param forSaleOnly признак отбора только продающихся мемов
     * @param sort порядок сортировки
     * @param page номер страницы, начиная с нуля
     * @return страница доступных мемов
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    ListResponse<MemeResponse> getFeed(
            @RequestParam(name = "title", required = false)
            String title,

            @RequestParam(name = "forSaleOnly", defaultValue = "false")
            boolean forSaleOnly,

            @RequestParam(name = "sort", defaultValue = "NEWEST")
            MemeSort sort,

            @RequestParam(name = "page", defaultValue = "0")
            @Min(value = 0, message = "Номер страницы не может быть отрицательным")
            int page
    );

    /**
     * Возвращает карточку доступного мема.
     * Засчитывает первый просмотр пользователем, если он не владеет мемом.
     *
     * @param memeId идентификатор мема
     * @return сведения о меме
     */
    @GetMapping("/{memeId}")
    @ResponseStatus(HttpStatus.OK)
    MemeResponse getMeme(
            @PathVariable
            UUID memeId
    );

    /**
     * Возвращает изображение мема с учётом прав доступа.
     *
     * @param memeId идентификатор мема
     * @return HTTP-ответ с файлом изображения
     */
    @GetMapping(
            value = "/{memeId}/image",
            produces = {
                    MediaType.IMAGE_JPEG_VALUE,
                    MediaType.IMAGE_PNG_VALUE
            }
    )
    ResponseEntity<Resource> getMemeImage(
            @PathVariable
            UUID memeId
    );

    /**
     * Возвращает коллекцию текущего пользователя.
     *
     * @param title название или его часть без учёта регистра; {@code null} — без поиска
     * @param forSaleOnly признак отбора только продающихся мемов
     * @return список мемов собственной коллекции
     */
    @GetMapping("/me/collection")
    @ResponseStatus(HttpStatus.OK)
    List<CollectionMemeResponse> getOwnCollection(
            @RequestParam(name = "title", required = false)
            String title,

            @RequestParam(name = "forSaleOnly", defaultValue = "false")
            boolean forSaleOnly
    );

    /**
     * Возвращает незаблокированные мемы из коллекции активного пользователя.
     *
     * @param userId идентификатор владельца коллекции
     * @param title название или его часть без учёта регистра; {@code null} — без поиска
     * @param forSaleOnly признак отбора только продающихся мемов
     * @return список доступных мемов коллекции
     */
    @GetMapping("/users/{userId}/collection")
    @ResponseStatus(HttpStatus.OK)
    List<CollectionMemeResponse> getUserCollection(
            @PathVariable
            UUID userId,

            @RequestParam(name = "title", required = false)
            String title,

            @RequestParam(name = "forSaleOnly", defaultValue = "false")
            boolean forSaleOnly
    );

    /**
     * Возвращает сведения о меме для модерации, включая заблокированный мем.
     * Административный просмотр не увеличивает счётчик просмотров.
     *
     * @param memeId идентификатор мема
     * @return сведения о меме для модерации
     */
    @GetMapping("/admin/{memeId}")
    @ResponseStatus(HttpStatus.OK)
    ModerationMemeResponse getMemeForModeration(
            @PathVariable
            UUID memeId
    );

    /**
     * Блокирует мем и закрывает его активное предложение о продаже.
     *
     * @param memeId идентификатор блокируемого мема
     * @param request причина блокировки
     */
    @PostMapping("/admin/{memeId}/block")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void blockMeme(
            @PathVariable
            UUID memeId,

            @Valid
            @RequestBody
            BlockMemeRequest request
    );

    /**
     * Снимает блокировку мема.
     *
     * @param memeId идентификатор разблокируемого мема
     */
    @PostMapping("/admin/{memeId}/unblock")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void unblockMeme(
            @PathVariable
            UUID memeId
    );
}