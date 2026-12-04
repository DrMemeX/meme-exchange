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

@RequestMapping("/api/v1/memes")
public interface MemeController {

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

    @GetMapping("/{memeId}")
    @ResponseStatus(HttpStatus.OK)
    MemeResponse getMeme(
            @PathVariable
            UUID memeId
    );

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

    @GetMapping("/me/collection")
    @ResponseStatus(HttpStatus.OK)
    List<CollectionMemeResponse> getOwnCollection(
            @RequestParam(name = "title", required = false)
            String title,

            @RequestParam(name = "forSaleOnly", defaultValue = "false")
            boolean forSaleOnly
    );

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

    @GetMapping("/admin/{memeId}")
    @ResponseStatus(HttpStatus.OK)
    ModerationMemeResponse getMemeForModeration(
            @PathVariable
            UUID memeId
    );

    @PostMapping("/admin/{memeId}/block")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void blockMeme(
            @PathVariable
            UUID memeId,

            @Valid
            @RequestBody
            BlockMemeRequest request
    );

    @PostMapping("/admin/{memeId}/unblock")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void unblockMeme(
            @PathVariable
            UUID memeId
    );
}