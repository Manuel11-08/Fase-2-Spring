package com.fase2.carreras.repository;

import com.fase2.carreras.model.Piloto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PilotoRepository extends JpaRepository<Piloto, Long> {

    // Buscar por nombre
    List<Piloto> findByNombre(String nombre);

    // Buscar por nombre y apellido
    List<Piloto> findByNombreAndApellido(String nombre, String apellido);

    // Ordenar por edad y nombre
    List<Piloto> findByEdadOrderByNombreAsc(int edad);

    // Contar pilotos por edad
    int countByEdad(int edad);

   
    @Query("SELECT p FROM Piloto p WHERE p.nombre = :nombre")
    List<Piloto> findPilotoByNombre(String nombre);
}
