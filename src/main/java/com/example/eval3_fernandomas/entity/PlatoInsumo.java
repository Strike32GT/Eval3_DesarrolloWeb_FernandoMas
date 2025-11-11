package com.example.eval3_fernandomas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PlatoInsumo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlatoInsumo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPlatoInsumo;

    @ManyToOne
    @JoinColumn(name = "idPlato")
    private Plato plato;

    @ManyToOne
    @JoinColumn(name = "idInsumo")
    private Insumo insumo;

    private Double cantidadUsada;
}
