package com.example.eval3_fernandomas.service;

import com.example.eval3_fernandomas.entity.Insumo;
import com.example.eval3_fernandomas.repository.InsumoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioService {
    private final InsumoRepository insumoRepository;

    public InventarioService(InsumoRepository insumoRepository) {
        this.insumoRepository = insumoRepository;
    }

    public List<Insumo> listar() {
        return insumoRepository.findAll();
    }

    public Insumo guardar(Insumo insumo) {
        return insumoRepository.save(insumo);
    }

    public Insumo buscarPorId(Integer id) {
        return insumoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        insumoRepository.deleteById(id);
    }
}
