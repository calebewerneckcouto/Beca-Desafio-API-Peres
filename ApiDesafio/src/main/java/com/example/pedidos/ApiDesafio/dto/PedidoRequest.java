package com.example.pedidos.ApiDesafio.dto;

import java.math.BigDecimal;

public record PedidoRequest(
        String cliente,
        String produto,
        Integer quantidade,
        BigDecimal valor
) {
}