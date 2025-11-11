package com.example.eval3_fernandomas.repository;

import com.example.eval3_fernandomas.entity.Factura;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacturaRepository extends JpaRepository<Factura, Integer> {
    @Override
    @EntityGraph(attributePaths = {"pedido", "pedido.mesa", "pedido.cliente"})
    List<Factura> findAll();
}