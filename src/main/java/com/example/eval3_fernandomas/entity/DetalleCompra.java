package com.example.eval3_fernandomas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "DetalleCompra")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleCompra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetalleCompra;

    @ManyToOne
    @JoinColumn(name = "idCompra")
    private Compra compra;

    @ManyToOne
    @JoinColumn(name = "idInsumo")
    private Insumo insumo;

    private Double cantidad;

    private Double precioUnitario;

    private Double subtotal;
}
