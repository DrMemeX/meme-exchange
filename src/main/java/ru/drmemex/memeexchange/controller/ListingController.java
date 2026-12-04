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

@RequestMapping("/api/v1/listings")
public interface ListingController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ListingResponse createListing(
            @Valid
            @RequestBody
            CreateListingRequest request
    );

    @GetMapping("/memes/{memeId}/active")
    @ResponseStatus(HttpStatus.OK)
    ListingResponse getActiveListing(
            @PathVariable
            UUID memeId
    );

    @PostMapping("/{listingId}/close")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void closeListing(
            @PathVariable
            UUID listingId
    );
}