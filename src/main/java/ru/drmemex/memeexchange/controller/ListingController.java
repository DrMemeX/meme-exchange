package ru.drmemex.memeexchange.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.request.listing.CreateListingRequest;
import ru.drmemex.memeexchange.dto.response.listing.ListingResponse;

import java.util.UUID;

/**
 * API управления предложениями о продаже мемов.
 */
@RequestMapping("/api/v1/listings")
public interface ListingController {

    /**
     * Выставляет собственный мем на продажу.
     * Цена предложения соответствует текущей оценке мема.
     *
     * @param request данные для создания предложения
     * @return сведения о предложении продажи
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ListingResponse createListing(
            @Valid
            @RequestBody
            CreateListingRequest request
    );

    /**
     * Возвращает действующее предложение о продаже указанного мема.
     *
     * @param memeId идентификатор мема
     * @return сведения об активном предложении
     */
    @GetMapping("/memes/{memeId}/active")
    @ResponseStatus(HttpStatus.OK)
    ListingResponse getActiveListing(
            @PathVariable
            UUID memeId
    );

    /**
     * Снимает собственный мем с продажи, закрывая активное предложение.
     *
     * @param listingId идентификатор закрываемого предложения
     */
    @PostMapping("/{listingId}/close")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void closeListing(
            @PathVariable
            UUID listingId
    );
}