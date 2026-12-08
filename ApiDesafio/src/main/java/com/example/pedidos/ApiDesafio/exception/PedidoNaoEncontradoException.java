package com.example.pedidos.ApiDesafio.exception;

public class PedidoNaoEncontradoException extends RuntimeException {

    public PedidoNaoEncontradoException(Long id) {
        super("Pedido nao encontrado com id " + id);
    }
}