package com.example.eval3_fernandomas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Mesa")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Mesa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMesa;

    @Column(nullable = false, unique = true)
    private Integer numero;

    @Column(nullable = false)
    private Integer capacidad;

    @Column(columnDefinition = "ENUM('disponible','ocupada','reservada','mantenimiento') default 'disponible'")
    private String estado;
}
