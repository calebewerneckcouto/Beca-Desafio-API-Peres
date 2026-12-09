package com.example.pedidos.ApiDesafio.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErroResponse(
        int status,
        String mensagem,
        LocalDateTime dataHora,
        Map<String, String> campos
) {

    public ErroResponse(int status, String mensagem) {
        this(status, mensagem, LocalDateTime.now(), null);
    }
}