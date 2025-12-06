package com.fase2.carreras.repository;

import com.fase2.carreras.model.Carrera;
import com.fase2.carreras.model.Piloto;
import com.fase2.carreras.model.Campeonato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarreraRepository extends JpaRepository<Carrera, Long> {

    // Buscar carreras por nombre
    List<Carrera> findByNombre(String nombre);

    // Buscar carreras por piloto
    List<Carrera> findByPiloto(Piloto piloto);

    // Buscar carreras por campeonato
    List<Carrera> findByCampeonato(Campeonato campeonato);  // Nueva consulta para encontrar carreras por campeonato

    // Eliminar carreras por piloto
    void deleteByPiloto(Piloto piloto);

    // Eliminar carreras por campeonato
    void deleteByCampeonato(Campeonato campeonato);  // Nueva consulta para eliminar carreras de un campeonato

    // Buscar carreras por fecha
    List<Carrera> findByFecha(String fecha);
}
