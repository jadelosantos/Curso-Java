package com.ejemplo.miprimerspringboot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InicioController {
    @GetMapping("/")
    public String inicio() {
        return "¡Hola! Mi primera aplicación con Spring Boot funciona.";
    }
}
