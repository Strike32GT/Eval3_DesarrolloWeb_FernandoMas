package com.example.eval3_fernandomas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Insumo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Insumo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idInsumo;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 50)
    private String unidadMedida;

    private Double stock;

    private Double stockMinimo;

    private Double precioCompra;

    @Column(columnDefinition = "ENUM('activo','inactivo') default 'activo'")
    private String estado;
}
