package com.ces2.clase5.controllers;

import com.ces2.clase5.models.Arquitecto;
import com.ces2.clase5.repositories.ArquitectoRepositorio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/arquitectos")
public class ArquitectoController {

    private final ArquitectoRepositorio repo;

    public ArquitectoController(ArquitectoRepositorio repo) {
        this.repo = repo;
    }

    // He fusionado los dos métodos en uno solo para que funcione la paginación
    @GetMapping
    public String listarArquitectos(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;

        List<Arquitecto> listaPaginada = repo.listarPaginado(page, pageSize);
        int totalElementos = repo.getTotalElements();

        // Calculamos el total de páginas
        int totalPaginas = (int) Math.ceil((double) totalElementos / pageSize);

        model.addAttribute("lista", listaPaginada);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPaginas);

        return "lista";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("arquitecto", new Arquitecto());
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("arquitecto") Arquitecto arc, BindingResult result) {
        if (result.hasErrors()) {
            return "formulario";
        }
        repo.crear(arc);
        return "redirect:/arquitectos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Integer id) {
        repo.eliminar(id);
        return "redirect:/arquitectos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Integer id, Model model) {
        Optional<Arquitecto> arquitecto = repo.buscar(id);
        if (arquitecto.isPresent()) {
            // El nombre "arquitecto" aquí debe ser igual al th:object="${arquitecto}"
            model.addAttribute("arquitecto", arquitecto.get());
            return "formulario_editar";
        }
        return "redirect:/arquitectos";
    }

    @PostMapping("/actualizar")
    public String actualizar(@Valid @ModelAttribute("arquitecto") Arquitecto arc,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "formulario_editar";
        }
        repo.actualizar(arc, arc.getId_arquitecto());
        return "redirect:/arquitectos";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam("id") Integer id, Model model) {
        List<Arquitecto> lista = new ArrayList<>();
        Arquitecto arc = repo.buscarPorId(id);
        if (arc != null) {
            lista.add(arc);
        }
        model.addAttribute("lista", lista);
        // Cuando buscamos, decimos que solo hay 1 página para que no se rompa el HTML
        model.addAttribute("totalPages", 1);
        model.addAttribute("currentPage", 0);
        return "lista";
    }
}