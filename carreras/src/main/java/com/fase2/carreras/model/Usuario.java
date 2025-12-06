package com.fase2.carreras.model;

import jakarta.persistence.*;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    private String correo;
    private String password;
    private String rol;

    @OneToOne(mappedBy = "usuario")
    private Mecanico mecanico;

   
}
