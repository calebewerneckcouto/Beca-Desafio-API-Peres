package com.example.pedidos.ApiDesafio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PedidoRequest(

        @NotBlank(message = "O cliente e obrigatorio")
        String cliente,

        @NotBlank(message = "O produto e obrigatorio")
        String produto,

        @NotNull(message = "A quantidade e obrigatoria")
        @Positive(message = "A quantidade deve ser maior que zero")
        Integer quantidade,

        @NotNull(message = "O valor e obrigatorio")
        @Positive(message = "O valor deve ser maior que zero")
        BigDecimal valor
) {
}