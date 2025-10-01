// ========== 3. REPOSITORIO USUARIO ==========
// src/main/java/com/biblioteca/repository/UsuarioRepository.java
package com.biblioteca.repository;

import com.biblioteca.model.Usuario;
import org.springframework.stereotype.Repository;
import java.util.*;
        import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();
    private AtomicLong contador = new AtomicLong(1);

    public UsuarioRepository() {
        // Usuario de prueba
        usuarios.add(new Usuario(contador.getAndIncrement(), "Admin", "admin@test.com", "123"));
    }

    public Usuario save(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setId(contador.getAndIncrement());
            usuarios.add(usuario);
        } else {
            usuarios.removeIf(u -> u.getId().equals(usuario.getId()));
            usuarios.add(usuario);
        }
        return usuario;
    }

    public Optional<Usuario> findByCorreoAndContraseña(String correo, String contraseña) {
        return usuarios.stream()
                .filter(u -> u.getCorreo().equals(correo) && u.getContraseña().equals(contraseña))
                .findFirst();
    }

    public Optional<Usuario> findByCorreo(String correo) {
        return usuarios.stream()
                .filter(u -> u.getCorreo().equals(correo))
                .findFirst();
    }

    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios);
    }
}