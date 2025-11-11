package com.example.eval3_fernandomas.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Plato")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Plato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPlato;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(columnDefinition = "ENUM('entrada','fondo','postre','bebida')", nullable = false)
    private String tipo;

    @Column(nullable = false)
    private Double precio;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(columnDefinition = "ENUM('activo','inactivo') default 'activo'")
    private String estado;
}
