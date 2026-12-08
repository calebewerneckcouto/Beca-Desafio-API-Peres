package com.example.pedidos.ApiDesafio.dto;

import com.example.pedidos.ApiDesafio.model.Pedido;


import java.math.BigDecimal;

public record PedidoResponse(
        Long id,
        String cliente,
        String produto,
        Integer quantidade,
        BigDecimal valor
) {

    public static PedidoResponse fromEntity(Pedido pedido) {
        return new PedidoResponse(
                pedido.getId(),
                pedido.getCliente(),
                pedido.getProduto(),
                pedido.getQuantidade(),
                pedido.getValor()
        );
    }
}