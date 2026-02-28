package com.sistema.disciplinario.controller;

import com.sistema.disciplinario.model.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/procesos")
@CrossOrigin(origins = "*")
public class ProcesoController {

    // Listas temporales para guardar los datos mientras el servidor esté encendido
    private List<NoticiaDisciplinaria> noticias = new ArrayList<>();
    private List<AsignacionProceso> asignaciones = new ArrayList<>();

    // --- MÓDULO 1: RECIBIR NOTICIA ---
    @PostMapping("/noticia")
    public String recibirNoticia(@RequestBody NoticiaDisciplinaria noticia) {
        noticia.setId((long) (noticias.size() + 1));
        noticias.add(noticia);
        return "Noticia registrada con éxito. ID asignado: " + noticia.getId();
    }

    // --- MÓDULO 2: ASIGNAR COMISIONADO (REPARTO) ---
    @PostMapping("/asignar")
    public String asignarComisionado(@RequestBody AsignacionProceso asignacion) {
        asignaciones.add(asignacion);
        return "Proceso asignado a: " + asignacion.getNombreComisionado();
    }

    // --- MÓDULO 4: CALIFICAR (ORDINARIO/VERBAL) ---
    @PostMapping("/calificar/{id}")
    public String calificarProceso(@PathVariable int id, @RequestParam String eleccion) {
        return "El proceso con ID " + id + " ha sido direccionado a JUICIO " + eleccion.toUpperCase();
    }

    // --- MÓDULO DE CONSULTA: LISTAR ASIGNACIONES (ESTO QUITA EL ERROR 404) ---
    @GetMapping("/listar-asignaciones")
    public List<AsignacionProceso> listarAsignaciones() {
        return asignaciones;
    }

    // --- MÓDULO DE CONSULTA: LISTAR TODAS LAS NOTICIAS ---
    @GetMapping("/listar-noticias")
    public List<NoticiaDisciplinaria> listarNoticias() {
        return noticias;
    }
    private List<FalloDisciplinario> fallos = new ArrayList<>();

    @PostMapping("/emitir-fallo")
    public String emitirFallo(@RequestBody FalloDisciplinario fallo) {
        fallos.add(fallo);
        return "Fallo registrado: El proceso ha sido resuelto como " + fallo.getDecision();
    }

    @GetMapping("/listar-fallos")
    public List<FalloDisciplinario> listarFallos() {
        return fallos;
    }
}
