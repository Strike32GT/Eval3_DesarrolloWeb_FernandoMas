package com.example.eval3_fernandomas.service;

import com.example.eval3_fernandomas.entity.Cliente;
import com.example.eval3_fernandomas.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) { this.repo = repo; }

    public List<Cliente> listar() { return repo.findAll(); }
    public Cliente guardar(Cliente c) { return repo.save(c); }
    public Optional<Cliente> buscarPorId(Integer id) { return repo.findById(id); }
    public void eliminar(Integer id) { repo.deleteById(id); }
}
