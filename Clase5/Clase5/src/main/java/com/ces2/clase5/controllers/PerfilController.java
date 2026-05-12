package com.ces2.clase5.controllers;

import com.ces2.clase5.models.PerfilProfesional;
import com.ces2.clase5.repositories.PerfilRepositorio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/perfiles")
public class PerfilController {

    private final PerfilRepositorio perfilRepo;

    public PerfilController(PerfilRepositorio perfilRepo) {
        this.perfilRepo = perfilRepo;
    }

    // Abre el formulario para CREAR un perfil nuevo
    @GetMapping("/nuevo/{id_arquitecto}")
    public String formularioPerfil(@PathVariable("id_arquitecto") Integer id_arquitecto, Model model) {
        PerfilProfesional perfil = new PerfilProfesional();
        perfil.setId_arquitecto(id_arquitecto);
        perfil.setId_perfil(0);

        model.addAttribute("perfil", perfil);
        String[] niveles = {"disenador", "jefeproyecto", "directorcreativo", "socio"};
        model.addAttribute("niveles", niveles);

        return "formulario_perfil";
    }

    @PostMapping("/procesarPerfil")
    public String procesarPerfil(@RequestParam("accion") String accion,
                                 @ModelAttribute("perfil") PerfilProfesional perfil) {

        if (accion.equals("ingresar")) {
            perfilRepo.crear(perfil);
        } else if (accion.equals("eliminar")) {
            perfilRepo.eliminar(perfil.getId_perfil());
        }

        return "redirect:/arquitectos";
    }

    @GetMapping("/ver/{id_arquitecto}")
    public String verDetalle(@PathVariable("id_arquitecto") Integer id_arquitecto, Model model) {
        PerfilProfesional perfil = perfilRepo.buscarPorArquitecto(id_arquitecto);
        if (perfil == null) {
            return "redirect:/arquitectos";
        }
        model.addAttribute("perfil", perfil);
        return "ver_perfil";
    }
}