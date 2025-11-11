package com.example.eval3_fernandomas.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "DetalleFactura")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleFactura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetalleFactura;

    @ManyToOne
    @JoinColumn(name = "idFactura")
    private Factura factura;

    private String concepto;

    private Double monto;
}
