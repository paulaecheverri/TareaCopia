package com.ces2.clase5.controllers;

import com.ces2.clase5.models.Proyecto;
import com.ces2.clase5.repositories.ProyectoRepositorio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/proyectos")
public class ProyectoController {

    private final ProyectoRepositorio proyectoRepo;

    public ProyectoController(ProyectoRepositorio proyectoRepo) {
        this.proyectoRepo = proyectoRepo;
    }

    @GetMapping("/arquitecto/{id}")
    public String listarProyectos(@PathVariable("id") Integer id, Model model) {
        List<Proyecto> proyectos = proyectoRepo.buscarPorArquitecto(id);
        System.out.println("Proyectos encontrados: " + proyectos.size()); // Esto saldrá en la consola de IntelliJ
        model.addAttribute("lista", proyectos);
        model.addAttribute("id_arquitecto", id);
        return "lista_proyectos";
    }

    @GetMapping("/nuevo/{id}")
    public String nuevoProyecto(@PathVariable("id") Integer id, Model model) {
        Proyecto p = new Proyecto();
        p.setId_arquitecto(id);
        model.addAttribute("proyecto", p);
        return "formulario_proyecto";
    }

    @PostMapping("/guardar")
    public String guardarProyecto(@Valid @ModelAttribute("proyecto") Proyecto proyecto,
                                  BindingResult result,
                                  Model model) {

        if (result.hasErrors()) {
            // Si hay errores, regresamos al formulario sin guardar
            return "formulario_proyecto";
        }

        proyectoRepo.crear(proyecto);
        return "redirect:/proyectos/arquitecto/" + proyecto.getId_arquitecto();
    }
    @GetMapping("/eliminar/{id}")
    public String eliminarProyecto(@PathVariable("id") Integer id) {
        // Obtenemos el ID del arquitecto antes de borrar para poder redirigir bien
        Optional<Proyecto> p = proyectoRepo.buscar(id);
        Integer idArq = p.isPresent() ? p.get().getId_arquitecto() : 1;

        proyectoRepo.eliminar(id);
        return "redirect:/proyectos/arquitecto/" + idArq;
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormEditar(@PathVariable("id") Integer id, Model model) {
        Optional<Proyecto> proyecto = proyectoRepo.buscar(id);
        if(proyecto.isPresent()) {
            model.addAttribute("proyecto", proyecto.get());
            return "formulario_proyecto_editar"; // Crea este HTML o reutiliza el anterior
        }
        return "redirect:/arquitectos";
    }

    @PostMapping("/actualizar")
    public String actualizarProyecto(@ModelAttribute Proyecto proyecto) {
        proyectoRepo.actualizar(proyecto, proyecto.getId_proyecto());
        return "redirect:/proyectos/arquitecto/" + proyecto.getId_arquitecto();
    }

}