package com.fase2.carreras.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Patrocinador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPatrocinador;

    private String nombre;
    private String pais;

    
    @OneToMany(mappedBy = "patrocinador")
    private List<Equipo> equipos;

    
}
