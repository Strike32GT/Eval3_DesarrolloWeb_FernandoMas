package com.example.eval3_fernandomas.service;

import com.example.eval3_fernandomas.entity.Pedido;
import com.example.eval3_fernandomas.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {
    private final PedidoRepository repo;

    public PedidoService(PedidoRepository repo) { this.repo = repo; }

    public List<Pedido> listar() { return repo.findAll(); }

    public Pedido crear(Pedido pedido) {
        if (pedido.getFechaHora() == null) pedido.setFechaHora(LocalDateTime.now());
        return repo.save(pedido);
    }

    public Optional<Pedido> buscarPorId(Integer id) { return repo.findById(id); }

    public Pedido actualizar(Pedido p) { return repo.save(p); }

    public void eliminar(Integer id) { repo.deleteById(id); }
}
