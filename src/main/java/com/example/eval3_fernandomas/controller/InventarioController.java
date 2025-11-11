package com.example.eval3_fernandomas.controller;

import com.example.eval3_fernandomas.service.InventarioService;
import com.example.eval3_fernandomas.entity.Insumo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inventario")
public class InventarioController {
    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("insumos", inventarioService.listar());
        return "inventario/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("insumo", new Insumo());
        return "inventario/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Insumo insumo) {
        inventarioService.guardar(insumo);
        return "redirect:/inventario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        var insumo = inventarioService.buscarPorId(id);
        if (insumo == null) return "redirect:/inventario";
        model.addAttribute("insumo", insumo);
        return "inventario/form";
    }

    @GetMapping("/eliminar/{id}")
    public String confirmarEliminar(@PathVariable Integer id, Model model) {
        var insumo = inventarioService.buscarPorId(id);
        if (insumo == null) return "redirect:/inventario";
        model.addAttribute("insumo", insumo);
        return "inventario/confirm-delete";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        inventarioService.eliminar(id);
        return "redirect:/inventario";
    }
}
