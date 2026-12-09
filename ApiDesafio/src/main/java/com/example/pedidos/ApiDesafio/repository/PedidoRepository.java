package com.example.pedidos.ApiDesafio.repository;

import com.example.pedidos.ApiDesafio.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    Optional<Pedido> findByClienteAndProduto(String cliente, String produto);
}