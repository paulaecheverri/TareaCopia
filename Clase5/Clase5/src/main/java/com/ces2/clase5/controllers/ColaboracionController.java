package com.ces2.clase5.controllers;

import com.ces2.clase5.models.Colaboracion;
import com.ces2.clase5.repositories.ColaboracionRepositorio;
import com.ces2.clase5.repositories.EquipoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/colaboraciones")
public class ColaboracionController {

    @Autowired
    private ColaboracionRepositorio colabRepo;

    // ESTO ES LO QUE FALTA:
    @Autowired
    private EquipoRepositorio equipoRepo;

    // Esta es la ruta que te daba el error 404
    @GetMapping("/arquitecto/{id}")
    public String listarColaboracionesPorArquitecto(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("listaEquipos", colabRepo.listarPorArquitecto(id));
        model.addAttribute("id_arquitecto", id); // Lo necesitamos para el botón "Asignar Nuevo"
        return "lista_colaboraciones"; // Nombre del archivo HTML que crearemos
    }
    // Método para mostrar el formulario de asignación
    @GetMapping("/nuevo/{id}")
    public String mostrarFormularioAsignar(@PathVariable("id") Integer id, Model model) {
        Colaboracion nuevaColab = new Colaboracion();
        nuevaColab.setId_arquitecto(id); // Pre-asignamos el arquitecto

        model.addAttribute("colaboracion", nuevaColab);
        // IMPORTANTE: Necesitamos la lista de equipos para el <select>
        model.addAttribute("listaEquipos", equipoRepo.listarTodos());
        return "formulario_colaboraciones";
    }

    // Método para guardar en la BD (Punto 18)
    @PostMapping("/guardar")
    public String guardarColaboracion(@ModelAttribute("colaboracion") Colaboracion colab) {
        colabRepo.guardar(colab);
        return "redirect:/colaboraciones/arquitecto/" + colab.getId_arquitecto();
    }

    // Cargar el formulario con los datos viejos
    @GetMapping("/editar/{id}")
    public String mostrarEditar(@PathVariable("id") Integer id, Model model) {
        Colaboracion c = colabRepo.buscarPorId(id);
        model.addAttribute("colaboracion", c);
        model.addAttribute("listaEquipos", equipoRepo.listarTodos());
        return "formulario_colaboraciones"; // Reutilizamos el mismo HTML
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute("colaboracion") Colaboracion colab) {
        // Aquí el repositorio debe ejecutar un UPDATE usando el id_colaboracion
        colabRepo.actualizar(colab);
        return "redirect:/colaboraciones/arquitecto/" + colab.getId_arquitecto();
    }

    // Eliminar directamente
    @GetMapping("/eliminar/{id}/{idArq}")
    public String eliminar(@PathVariable("id") Integer id, @PathVariable("idArq") Integer idArq) {
        colabRepo.eliminar(id);
        return "redirect:/colaboraciones/arquitecto/" + idArq;
    }
}