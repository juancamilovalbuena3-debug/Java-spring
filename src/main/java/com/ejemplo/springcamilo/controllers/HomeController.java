
package com.ejemplo.springcamilo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("mensaje", "Hola mundo, soy Camilo");
        return "index";
    }

    @PostMapping("/enviar")
    public String enviar(@RequestParam("nombre") String nombre, Model model) {
        model.addAttribute("mensaje", "Hola " + nombre + ", ¡bienvenido a Spring Boot!");
        return "index";
    }
}
