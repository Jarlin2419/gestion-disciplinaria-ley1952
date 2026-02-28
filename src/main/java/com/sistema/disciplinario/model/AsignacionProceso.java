package com.sistema.disciplinario.model;

import jakarta.persistence.*;

@Entity
public class AsignacionProceso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreComisionado;
    private String cedulaComisionado;

    // Constructor vacío obligatorio para JPA
    public AsignacionProceso() {}

    // --- GETTERS Y SETTERS (ESTO QUITA EL ERROR ROJO) ---
    public String getNombreComisionado() {
        return nombreComisionado;
    }

    public void setNombreComisionado(String nombreComisionado) {
        this.nombreComisionado = nombreComisionado;
    }

    public String getCedulaComisionado() {
        return cedulaComisionado;
    }

    public void setCedulaComisionado(String cedulaComisionado) {
        this.cedulaComisionado = cedulaComisionado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
