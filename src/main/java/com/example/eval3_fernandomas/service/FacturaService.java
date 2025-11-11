package com.example.eval3_fernandomas.service;

import com.example.eval3_fernandomas.entity.Factura;
import com.example.eval3_fernandomas.repository.FacturaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FacturaService {
    private final FacturaRepository repo;

    public FacturaService(FacturaRepository repo) { this.repo = repo; }

    public List<Factura> listar() { return repo.findAll(); }

    public Factura crear(Factura f) {
        if (f.getFechaEmision() == null) f.setFechaEmision(LocalDateTime.now());
        return repo.save(f);
    }

    public Optional<Factura> buscarPorId(Integer id) { return repo.findById(id); }

    public void eliminar(Integer id) { repo.deleteById(id); }
}
