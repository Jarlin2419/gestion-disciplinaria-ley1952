package com.sistema.disciplinario.model;

import jakarta.persistence.*;

@Entity
public class FalloDisciplinario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String decision; // "ABSOLUTORIO" o "SANCIONATORIO"
    private String sancion;  // "Destitución", "Suspensión" o "Multa"
    private String descripcion;

    // Getters y Setters
    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }
    public String getSancion() { return sancion; }
    public void setSancion(String sancion) { this.sancion = sancion; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}