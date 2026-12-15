package com.ejemplo.buscadortecnologias.controller;

import com.ejemplo.buscadortecnologias.model.Fecha;
import com.ejemplo.buscadortecnologias.repository.FechaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class FechaController {

    private final FechaRepository repository;

    public FechaController(FechaRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        List<Fecha> resultados = repository.fechas();
        model.addAttribute("fechas", resultados);
        model.addAttribute("total", resultados.size());
        return "index";
    }
}
