package com.sistema.disciplinario.controller;

import com.sistema.disciplinario.model.NoticiaDisciplinaria;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/noticias")
@CrossOrigin(origins = "*")
public class NoticiaController {

    private List<NoticiaDisciplinaria> noticiasDB = new ArrayList<>();

    @PostMapping("/crear")
    public String crear(@RequestBody NoticiaDisciplinaria noticia) {
        noticiasDB.add(noticia);
        return "Noticia guardada con éxito bajo la Ley 1952";
    }

    @GetMapping("/listar")
    public List<NoticiaDisciplinaria> listar() {
        return noticiasDB;
    }
}
