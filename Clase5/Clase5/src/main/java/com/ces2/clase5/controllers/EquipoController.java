package com.ces2.clase5.controllers;

import com.ces2.clase5.models.EquipoConstruccion;
import com.ces2.clase5.repositories.EquipoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/equipos")
public class EquipoController {

    @Autowired
    private EquipoRepositorio equipoRepo;

    @GetMapping("/nuevo")
    public String formularioEquipo(Model model) {
        model.addAttribute("equipo", new EquipoConstruccion());
        return "formulario_equipo";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("equipo") EquipoConstruccion equipo) {
        equipoRepo.crear(equipo); // Necesitaremos crear este método en el repo
        return "redirect:/arquitectos"; // O a una lista de equipos
    }
}