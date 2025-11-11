package com.example.eval3_fernandomas.controller;


import com.example.eval3_fernandomas.entity.Mesa;
import com.example.eval3_fernandomas.service.MesaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/mesas")
public class MesaController {
    private final MesaService service;
    public MesaController(MesaService service){ this.service = service; }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("mesas", service.listar());
        return "mesas/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("mesa", new Mesa());
        return "mesas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Mesa mesa){
        service.guardar(mesa);
        return "redirect:/mesas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        var mesa = service.buscarPorId(id).orElse(null);
        if (mesa == null) return "redirect:/mesas";
        model.addAttribute("mesa", mesa);
        return "mesas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String confirmarEliminar(@PathVariable Integer id, Model model) {
        var mesa = service.buscarPorId(id).orElse(null);
        if (mesa == null) return "redirect:/mesas";
        model.addAttribute("mesa", mesa);
        return "mesas/confirm-delete";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/mesas";
    }
}
