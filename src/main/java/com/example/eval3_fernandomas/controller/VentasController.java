package com.example.eval3_fernandomas.controller;

import com.example.eval3_fernandomas.service.FacturaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ventas")
public class VentasController {
    private final FacturaService facturaService;

    public VentasController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping
    public String listar(Model model) {
        var facturas = facturaService.listar();
        model.addAttribute("facturas", facturas);
        
        // Calcular totales
        double totalVentas = facturas.stream()
            .mapToDouble(f -> f.getTotal() != null ? f.getTotal() : 0.0)
            .sum();
        model.addAttribute("totalVentas", totalVentas);
        
        // Calcular por método de pago
        double ventasEfectivo = facturas.stream()
            .filter(f -> "efectivo".equals(f.getMetodoPago()))
            .mapToDouble(f -> f.getTotal() != null ? f.getTotal() : 0.0)
            .sum();
        model.addAttribute("ventasEfectivo", ventasEfectivo);
        
        double ventasTarjeta = facturas.stream()
            .filter(f -> "tarjeta".equals(f.getMetodoPago()))
            .mapToDouble(f -> f.getTotal() != null ? f.getTotal() : 0.0)
            .sum();
        model.addAttribute("ventasTarjeta", ventasTarjeta);
        
        double ventasYape = facturas.stream()
            .filter(f -> "yape".equals(f.getMetodoPago()))
            .mapToDouble(f -> f.getTotal() != null ? f.getTotal() : 0.0)
            .sum();
        model.addAttribute("ventasYape", ventasYape);
        
        return "ventas/list";
    }
}

