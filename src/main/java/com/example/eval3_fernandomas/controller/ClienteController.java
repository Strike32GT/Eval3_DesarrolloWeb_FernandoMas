package com.example.eval3_fernandomas.controller;

import com.example.eval3_fernandomas.entity.Cliente;
import com.example.eval3_fernandomas.service.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService service;
    public ClienteController(ClienteService service){ this.service = service; }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("clientes", service.listar());
        return "clientes/list"; // templates/clientes/list.html
    }

    @GetMapping("/nuevo")
    public String nuevoForm(Model model){
        model.addAttribute("cliente", new Cliente());
        return "clientes/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cliente cliente){
        service.guardar(cliente);
        return "redirect:/clientes";
    }
}
