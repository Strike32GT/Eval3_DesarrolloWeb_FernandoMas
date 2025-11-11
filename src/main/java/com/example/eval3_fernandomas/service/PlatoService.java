package com.example.eval3_fernandomas.service;

import com.example.eval3_fernandomas.entity.Plato;
import com.example.eval3_fernandomas.repository.PlatoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlatoService {
    private final PlatoRepository platoRepository;

    public PlatoService(PlatoRepository platoRepository) {
        this.platoRepository = platoRepository;
    }

    public List<Plato> listar() {
        return platoRepository.findAll();
    }

    public void guardar(Plato plato) {
        platoRepository.save(plato);
    }

    public Plato buscarPorId(Integer id) {
        return platoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        platoRepository.deleteById(id);
    }
}
