// ========== 6. SERVICIO BIBLIOTECA ==========
// src/main/java/com/biblioteca/service/BibliotecaService.java
package com.biblioteca.service;

import com.biblioteca.model.Biblioteca;
import com.biblioteca.repository.BibliotecaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BibliotecaService {

    @Autowired
    private BibliotecaRepository bibliotecaRepository;

    public List<Biblioteca> listarPorUsuario(Long usuarioId) {
        return bibliotecaRepository.findByUsuarioId(usuarioId);
    }

    public Biblioteca guardar(Biblioteca biblioteca) {
        return bibliotecaRepository.save(biblioteca);
    }

    public Optional<Biblioteca> buscarPorId(Long id) {
        return bibliotecaRepository.findById(id);
    }

    public void eliminar(Long id) {
        bibliotecaRepository.deleteById(id);
    }

    public Biblioteca actualizar(Biblioteca biblioteca) {
        return bibliotecaRepository.save(biblioteca);
    }
}