package com.example.eval3_fernandomas.service;

import com.example.eval3_fernandomas.entity.Usuario;
import com.example.eval3_fernandomas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listar() { return repo.findAll(); }

    public Usuario crear(Usuario u) {
        // encriptar contraseña antes de guardar
        u.setContrasenia(passwordEncoder.encode(u.getContrasenia()));
        return repo.save(u);
    }

    public Optional<Usuario> buscarPorNombre(String nombre) { return repo.findByNombreUsuario(nombre); }

    public Optional<Usuario> buscarPorId(Integer id) { return repo.findById(id); }
}


