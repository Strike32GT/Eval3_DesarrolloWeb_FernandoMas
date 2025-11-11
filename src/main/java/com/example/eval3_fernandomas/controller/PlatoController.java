package com.example.eval3_fernandomas.controller;

import com.example.eval3_fernandomas.entity.Plato;
import com.example.eval3_fernandomas.service.ClienteService;
import com.example.eval3_fernandomas.service.MesaService;
import com.example.eval3_fernandomas.service.PedidoService;
import com.example.eval3_fernandomas.service.UsuarioService;
import com.example.eval3_fernandomas.service.FacturaService;
import com.example.eval3_fernandomas.service.InventarioService;
import com.example.eval3_fernandomas.entity.Plato;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/platos")
public class PlatoController {
    private final com.example.eval3_fernandomas.service.PlatoService service;

    public PlatoController(com.example.eval3_fernandomas.service.PlatoService service){
        this.service = service;
    }

    @GetMapping
    public String listar(Model model){
        var platos = service.listar();
        model.addAttribute("platos", platos);
        
        // Calcular contadores por tipo
        long entradasCount = platos.stream()
            .filter(p -> "entrada".equals(p.getTipo()))
            .count();
        model.addAttribute("entradasCount", entradasCount);
        
        long fondosCount = platos.stream()
            .filter(p -> "fondo".equals(p.getTipo()))
            .count();
        model.addAttribute("fondosCount", fondosCount);
        
        long postresCount = platos.stream()
            .filter(p -> "postre".equals(p.getTipo()))
            .count();
        model.addAttribute("postresCount", postresCount);
        
        long bebidasCount = platos.stream()
            .filter(p -> "bebida".equals(p.getTipo()))
            .count();
        model.addAttribute("bebidasCount", bebidasCount);
        
        return "platos/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("plato", new Plato());
        return "platos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Plato plato){
        service.guardar(plato);
        return "redirect:/platos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        var plato = service.buscarPorId(id);
        if (plato == null) return "redirect:/platos";
        model.addAttribute("plato", plato);
        return "platos/form";
    }

    @GetMapping("/eliminar/{id}")
    public String confirmarEliminar(@PathVariable Integer id, Model model) {
        var plato = service.buscarPorId(id);
        if (plato == null) return "redirect:/platos";
        model.addAttribute("plato", plato);
        return "platos/confirm-delete";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/platos";
    }
}
