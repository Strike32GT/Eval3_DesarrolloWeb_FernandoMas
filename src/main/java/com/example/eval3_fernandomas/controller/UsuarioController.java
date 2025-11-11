package com.example.eval3_fernandomas.controller;

import com.example.eval3_fernandomas.entity.Usuario;
import com.example.eval3_fernandomas.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service){ this.service = service; }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("usuarios", service.listar());
        return "usuarios/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("usuario", new Usuario());
        return "usuarios/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario){
        service.crear(usuario);
        return "redirect:/usuarios";
    }
}
