package com.example.eval3_fernandomas.entity;

import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;

@Entity
@Table(name = "Factura")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFactura;

    @ManyToOne
    @JoinColumn(name = "idPedido")
    private Pedido pedido;

    private LocalDateTime fechaEmision;

    private Double total;

    @Column(columnDefinition = "ENUM('efectivo','tarjeta','yape') default 'efectivo'")
    private String metodoPago;

    @Column(columnDefinition = "ENUM('pendiente','pagado') default 'pendiente'")
    private String estado;
}
