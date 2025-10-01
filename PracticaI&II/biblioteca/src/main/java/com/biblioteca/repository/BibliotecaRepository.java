// ========== 4. REPOSITORIO BIBLIOTECA ==========
// src/main/java/com/biblioteca/repository/BibliotecaRepository.java
package com.biblioteca.repository;

import com.biblioteca.model.Biblioteca;
import org.springframework.stereotype.Repository;
import java.util.*;
        import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class BibliotecaRepository {
    private List<Biblioteca> bibliotecas = new ArrayList<>();
    private AtomicLong contador = new AtomicLong(1);

    public BibliotecaRepository() {
        // Datos de prueba
        bibliotecas.add(new Biblioteca(contador.getAndIncrement(), "Biblioteca Central", "Centro de la Ciudad", 1L));
        bibliotecas.add(new Biblioteca(contador.getAndIncrement(), "Biblioteca Norte", "Zona Norte", 1L));
    }

    public Biblioteca save(Biblioteca biblioteca) {
        if (biblioteca.getIdBiblioteca() == null) {
            biblioteca.setIdBiblioteca(contador.getAndIncrement());
            bibliotecas.add(biblioteca);
        } else {
            bibliotecas.removeIf(b -> b.getIdBiblioteca().equals(biblioteca.getIdBiblioteca()));
            bibliotecas.add(biblioteca);
        }
        return biblioteca;
    }

    public List<Biblioteca> findByUsuarioId(Long usuarioId) {
        return bibliotecas.stream()
                .filter(b -> b.getUsuarioId().equals(usuarioId))
                .collect(Collectors.toList());
    }

    public Optional<Biblioteca> findById(Long id) {
        return bibliotecas.stream()
                .filter(b -> b.getIdBiblioteca().equals(id))
                .findFirst();
    }

    public void deleteById(Long id) {
        bibliotecas.removeIf(b -> b.getIdBiblioteca().equals(id));
    }

    public List<Biblioteca> findAll() {
        return new ArrayList<>(bibliotecas);
    }
}
