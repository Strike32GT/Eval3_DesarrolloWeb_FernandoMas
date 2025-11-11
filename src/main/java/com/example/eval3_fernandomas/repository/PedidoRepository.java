package com.example.eval3_fernandomas.repository;

import com.example.eval3_fernandomas.entity.Pedido;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
    @Override
    @EntityGraph(attributePaths = {"cliente", "mesa"})
    List<Pedido> findAll();
}