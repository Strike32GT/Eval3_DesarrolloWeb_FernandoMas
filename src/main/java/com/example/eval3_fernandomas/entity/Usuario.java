package com.example.eval3_fernandomas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuario;

    @Column(nullable = false, unique = true, length = 50)
    private String nombreUsuario;

    @Column(name = "contraseña", nullable = false, length = 255)
    private String contrasenia; // mapeado a la columna contraseña

    @Column(columnDefinition = "ENUM('admin','mozo','cajero','cocinero')", nullable = false)
    private String rol;

    @Column(columnDefinition = "ENUM('activo','inactivo') default 'activo'")
    private String estado;
}
