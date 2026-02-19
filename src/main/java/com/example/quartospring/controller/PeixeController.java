package com.example.quartospring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.quartospring.entity.Peixe;
import com.example.quartospring.service.PeixeService;

@Controller
@RequestMapping("/peixes")
public class PeixeController {

    private final PeixeService service;

    public PeixeController(PeixeService service) {
        this.service = service;
    }

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("peixes", service.listarPeixes());
        model.addAttribute("peixe", new Peixe());
        return "peixes/index";
    }

    // CRIAR
    @PostMapping
    public String criar(Peixe peixe) {
        service.salvarPeixe(peixe);
        return "redirect:/peixes";
    }

    // FORM EDITAR
    @GetMapping("/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        model.addAttribute("peixe", service.buscarPorId(id));
        return "peixes/editar";
    }

    // UPDATE (PUT REAL)
    @PutMapping("/{id}")
    public String atualizar(@PathVariable Long id, Peixe peixe) {
        peixe.setId(id);
        service.salvarPeixe(peixe);
        return "redirect:/peixes";
    }

    // DELETE REAL
    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        service.deletar(id);
        return "redirect:/peixes";
    }
}

