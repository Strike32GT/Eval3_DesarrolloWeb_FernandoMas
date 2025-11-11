package com.example.eval3_fernandomas.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPedido;

    @ManyToOne
    @JoinColumn(name = "idCliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "idMesa")
    private Mesa mesa;

    private LocalDateTime fechaHora;

    @Column(columnDefinition = "ENUM('pendiente','en preparación','servido','cerrado') default 'pendiente'")
    private String estado;
}
