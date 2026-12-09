package com.example.pedidos.ApiDesafio.exception;

public class PedidoDuplicadoException extends RuntimeException {

    public PedidoDuplicadoException(String cliente, String produto) {
        super("Pedido duplicado: já existe um pedido para o cliente '" + cliente + "' com o produto '" + produto + "'");
    }
}
