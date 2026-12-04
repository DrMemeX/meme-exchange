package ru.drmemex.memeexchange.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.request.trade.BuyMemeRequest;
import ru.drmemex.memeexchange.dto.response.trade.TradeResponse;

@RequestMapping("/api/v1/trades")
public interface TradeController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    TradeResponse buyMeme(
            @Valid
            @RequestBody
            BuyMemeRequest request
    );
}