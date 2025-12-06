package com.fase2.carreras.controller;

import com.fase2.carreras.model.Piloto;
import com.fase2.carreras.repository.PilotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pilotos")
public class PilotoController {

    @Autowired
    private PilotoRepository pilotoRepository;

    // Listado de pilotos
    @GetMapping
    public String listPilotos(Model model) {
        model.addAttribute("pilotos", pilotoRepository.findAll()); 
        return "pilotos/lista"; 
    }

    // Crear nuevo piloto
    @GetMapping("/nuevo")
    public String nuevoPiloto(Model model) {
        model.addAttribute("piloto", new Piloto()); 
        return "pilotos/nuevo"; 
    }

    @PostMapping("/crear")
    public String crearPiloto(@ModelAttribute Piloto piloto) {
        pilotoRepository.save(piloto); 
        return "redirect:/pilotos"; 
    }

   
    @GetMapping("/editar/{id}")
    public String editarPiloto(@PathVariable Long id, Model model) {
       
        Piloto piloto = pilotoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID de Piloto inválido:" + id));
            
        model.addAttribute("piloto", piloto); 
        return "pilotos/editar"; 
    }

    @PostMapping("/modificar")
    public String modificarPiloto(@ModelAttribute Piloto piloto) {
        pilotoRepository.save(piloto); 
        return "redirect:/pilotos"; 
    }

    // Eliminar piloto
    @GetMapping("/eliminar/{id}")
    public String eliminarPiloto(@PathVariable Long id) {
        pilotoRepository.deleteById(id); 
        return "redirect:/pilotos"; 
    }

    // Ver detalles del piloto
    @GetMapping("/detalle/{id}")
    public String detallePiloto(@PathVariable Long id, Model model) {
        Piloto piloto = pilotoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID de Piloto inválido:" + id));
            
        model.addAttribute("piloto", piloto); 
        return "pilotos/detalle"; 
    }
}