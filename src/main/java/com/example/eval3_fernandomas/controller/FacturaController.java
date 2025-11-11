package com.example.eval3_fernandomas.controller;

import com.example.eval3_fernandomas.entity.Factura;
import com.example.eval3_fernandomas.service.FacturaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/facturas")
public class FacturaController {
    private final FacturaService service;
    public FacturaController(FacturaService service){ this.service = service; }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("facturas", service.listar());
        return "facturas/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("factura", new Factura());
        return "facturas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Factura factura){
        service.crear(factura);
        return "redirect:/facturas";
    }
}
