// ========== 2. MODELO BIBLIOTECA ==========
// src/main/java/com/biblioteca/model/Biblioteca.java
package com.biblioteca.model;

public class Biblioteca {
    private Long idBiblioteca;
    private String nombre;
    private String ubicacion;
    private Long usuarioId; // Para asociar con el usuario logueado

    public Biblioteca() {}

    public Biblioteca(Long idBiblioteca, String nombre, String ubicacion, Long usuarioId) {
        this.idBiblioteca = idBiblioteca;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.usuarioId = usuarioId;
    }

    // Getters y Setters
    public Long getIdBiblioteca() { return idBiblioteca; }
    public void setIdBiblioteca(Long idBiblioteca) { this.idBiblioteca = idBiblioteca; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
}

