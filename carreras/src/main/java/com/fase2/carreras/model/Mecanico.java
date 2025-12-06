package com.fase2.carreras.model;

import jakarta.persistence.*;

@Entity
public class Mecanico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMecanico;

    private String nombre;
    private int experienciaAnios;

   
    @OneToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    
}
