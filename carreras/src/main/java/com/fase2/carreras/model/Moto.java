package com.fase2.carreras.model;

import jakarta.persistence.*;

@Entity
public class Moto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMoto;

    private String modelo;
    private String marca;
    private String cilindrada;

  
    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

   
    @ManyToOne
    @JoinColumn(name = "id_piloto")
    private Piloto piloto;

    
}
