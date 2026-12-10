package com.example.pedidos.ApiDesafio.service;

import com.example.pedidos.ApiDesafio.dto.PedidoRequest;
import com.example.pedidos.ApiDesafio.dto.PedidoResponse;
import com.example.pedidos.ApiDesafio.exception.PedidoNaoEncontradoException;
import com.example.pedidos.ApiDesafio.model.Pedido;
import com.example.pedidos.ApiDesafio.repository.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {

    @Mock
    private PedidoRepository repository;

    @InjectMocks
    private PedidoService service;

    private Pedido novoPedido() {
        Pedido pedido = new Pedido();
        pedido.setId(1L);
        pedido.setCliente("Maria");
        pedido.setProduto("Notebook");
        pedido.setQuantidade(1);
        pedido.setValor(new BigDecimal("3500.00"));
        return pedido;
    }

    @Test
    void deveListarPedidos() {
        when(repository.findAll()).thenReturn(List.of(novoPedido()));

        List<PedidoResponse> lista = service.listar();

        assertEquals(1, lista.size());
        assertEquals("Maria", lista.get(0).cliente());
    }

    @Test
    void deveBuscarPedidoPorId() {
        when(repository.findById(1L)).thenReturn(Optional.of(novoPedido()));

        PedidoResponse resposta = service.buscarPorId(1L);

        assertEquals(1L, resposta.id());
        assertEquals("Notebook", resposta.produto());
    }

    @Test
    void deveLancarErroQuandoPedidoNaoExiste() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(PedidoNaoEncontradoException.class, () -> service.buscarPorId(99L));
    }

    @Test
    void deveCriarPedido() {
        PedidoRequest request = new PedidoRequest("Maria", "Notebook", 1, new BigDecimal("3500.00"));
        when(repository.save(any(Pedido.class))).thenReturn(novoPedido());

        PedidoResponse resposta = service.criar(request);

        assertEquals(1L, resposta.id());
        assertEquals("Maria", resposta.cliente());
        verify(repository).save(any(Pedido.class));
    }

    @Test
    void deveAtualizarPedido() {
        PedidoRequest request = new PedidoRequest("Maria", "Mouse", 2, new BigDecimal("100.00"));
        when(repository.findById(1L)).thenReturn(Optional.of(novoPedido()));
        when(repository.save(any(Pedido.class))).thenAnswer(invocacao -> invocacao.getArgument(0));

        PedidoResponse resposta = service.atualizar(1L, request);

        assertEquals("Mouse", resposta.produto());
        assertEquals(2, resposta.quantidade());
    }

    @Test
    void deveDeletarPedido() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deletar(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void naoDeveDeletarPedidoQueNaoExiste() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThrows(PedidoNaoEncontradoException.class, () -> service.deletar(99L));
        verify(repository, never()).deleteById(any());
    }
}