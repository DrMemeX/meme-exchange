package ru.drmemex.memeexchange.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.request.trade.BuyMemeRequest;
import ru.drmemex.memeexchange.dto.response.trade.TradeResponse;

/**
 * API покупки мемов.
 */
@RequestMapping("/api/v1/trades")
public interface TradeController {

    /**
     * Покупает мем по действующему предложению и подтверждённой цене.
     * Повторный запрос с тем же идентификатором и данными
     * возвращает результат завершённой сделки без повторного списания.
     *
     * @param request данные для покупки мема
     * @return сведения о завершённой сделке
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    TradeResponse buyMeme(
            @Valid
            @RequestBody
            BuyMemeRequest request
    );
}