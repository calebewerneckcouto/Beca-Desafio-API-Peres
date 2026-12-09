package com.example.pedidos.ApiDesafio.service;

import com.example.pedidos.ApiDesafio.dto.PedidoRequest;
import com.example.pedidos.ApiDesafio.dto.PedidoResponse;
import com.example.pedidos.ApiDesafio.exception.PedidoNaoEncontradoException;
import com.example.pedidos.ApiDesafio.exception.PedidoDuplicadoException;
import com.example.pedidos.ApiDesafio.model.Pedido;
import com.example.pedidos.ApiDesafio.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public List<PedidoResponse> listar() {
        return repository.findAll()
                .stream()
                .map(PedidoResponse::fromEntity)
                .toList();
    }

    public PedidoResponse buscarPorId(Long id) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new PedidoNaoEncontradoException(id));
        return PedidoResponse.fromEntity(pedido);
    }

    public PedidoResponse criar(PedidoRequest request) {
        validarDuplicata(request);
        Pedido pedido = new Pedido();
        pedido.setCliente(request.cliente());
        pedido.setProduto(request.produto());
        pedido.setQuantidade(request.quantidade());
        pedido.setValor(request.valor());
        return PedidoResponse.fromEntity(repository.save(pedido));
    }

    public PedidoResponse atualizar(Long id, PedidoRequest request) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new PedidoNaoEncontradoException(id));
        pedido.setCliente(request.cliente());
        pedido.setProduto(request.produto());
        pedido.setQuantidade(request.quantidade());
        pedido.setValor(request.valor());
        return PedidoResponse.fromEntity(repository.save(pedido));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new PedidoNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    private void validarDuplicata(PedidoRequest request) {
        repository.findByClienteAndProduto(request.cliente(), request.produto())
                .ifPresent(p -> {
                    throw new PedidoDuplicadoException(request.cliente(), request.produto());
                });
    }
}