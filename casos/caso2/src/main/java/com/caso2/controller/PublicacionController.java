package com.caso2.controller;

import com.caso2.domain.Publicacion;
import com.caso2.service.PublicacionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@Slf4j
public class PublicacionController {

    @Autowired
    private PublicacionService publicacionService;

    @GetMapping("/publicacion/listado")
    public String listado(Model model) {
        var publicaciones = publicacionService.getPublicaciones();
        model.addAttribute("publicaciones", publicaciones);
        model.addAttribute("totalPublicaciones", publicaciones.size());
        return "/publicacion/listado";
    }

    @PostMapping("/publicacion/guardar")
    public String guardarPublicacion(Publicacion publicacion, Model model) {
        publicacionService.save(publicacion);
        return "redirect:/publicacion/listado";
    }

    @GetMapping("/publicacion/modificar/{idPublicacion}")
    public String modificarPublicacion(Publicacion publicacion, Model model) {
        publicacion = publicacionService.getPublicacion(publicacion);
        model.addAttribute("publicacion", publicacion);
        return "/publicacion/modificar";
    }
}
