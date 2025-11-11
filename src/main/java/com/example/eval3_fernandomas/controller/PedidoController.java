package com.example.eval3_fernandomas.controller;

import com.example.eval3_fernandomas.entity.Pedido;
import com.example.eval3_fernandomas.service.PedidoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;
    public PedidoController(PedidoService service){ this.service = service; }

    @GetMapping
    public String listar(Model model){
        var pedidos = service.listar();
        model.addAttribute("pedidos", pedidos);
        
        // Calcular contadores por estado
        long pendientesCount = pedidos.stream()
            .filter(p -> "pendiente".equals(p.getEstado()))
            .count();
        model.addAttribute("pendientesCount", pendientesCount);
        
        long enPreparacionCount = pedidos.stream()
            .filter(p -> "en preparación".equals(p.getEstado()))
            .count();
        model.addAttribute("enPreparacionCount", enPreparacionCount);
        
        long servidosCount = pedidos.stream()
            .filter(p -> "servido".equals(p.getEstado()))
            .count();
        model.addAttribute("servidosCount", servidosCount);
        
        return "pedidos/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("pedido", new Pedido());
        return "pedidos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Pedido pedido){
        service.crear(pedido);
        return "redirect:/pedidos";
    }
}
