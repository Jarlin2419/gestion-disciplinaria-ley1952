package com.sistema.disciplinario.model;

import jakarta.persistence.*;
import java.time.LocalDate;



@Entity
public class NoticiaDisciplinaria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campos solicitados Ley 1952
    private String motivo;
    private LocalDate fecha;
    private String pais;
    private String departamento;
    private String municipio;
    private String direccion;
    private String conducta;
    private String quejoso;
    private String investigado;

    @Enumerated(EnumType.STRING)
    private Valoracion noticiaValoracion;

    public enum Valoracion {
        INHIBITORIO, PREVIA, INVESTIGACION_DISCIPLINARIA
    }

    // Getters y Setters (Necesarios para que los datos fluyan)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getInvestigado() { return investigado; }
    public void setInvestigado(String investigado) { this.investigado = investigado; }
    public Valoracion getNoticiaValoracion() { return noticiaValoracion; }
    public void setNoticiaValoracion(Valoracion noticiaValoracion) { this.noticiaValoracion = noticiaValoracion; }

    // Dentro de la clase NoticiaDisciplinaria añade:
    private boolean presentoAlegatos;
    private String contenidoAlegatos;

    @Enumerated(EnumType.STRING)
    private TipoJuicio tipoJuicio; // ORDINARIO o VERBAL

    public enum TipoJuicio { ORDINARIO, VERBAL }
}