package com.fase2.carreras.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Circuito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCircuito;

    private String nombre;
    private String pais;
    private double longitudKm;

    
    @OneToMany(mappedBy = "circuito", cascade = CascadeType.ALL)
    private List<Carrera> carreras;

    
}
