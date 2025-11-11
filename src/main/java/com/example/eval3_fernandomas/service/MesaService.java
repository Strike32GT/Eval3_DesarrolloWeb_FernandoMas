package com.example.eval3_fernandomas.service;

import com.example.eval3_fernandomas.entity.Mesa;
import com.example.eval3_fernandomas.repository.MesaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MesaService {
    private final MesaRepository repo;

    public MesaService(MesaRepository repo) { this.repo = repo; }

    public List<Mesa> listar() { return repo.findAll(); }
    public Mesa guardar(Mesa m) { return repo.save(m); }
    public Optional<Mesa> buscarPorId(Integer id) { return repo.findById(id); }
    public void eliminar(Integer id) { repo.deleteById(id); }
}
