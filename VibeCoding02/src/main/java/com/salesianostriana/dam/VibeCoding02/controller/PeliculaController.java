package com.salesianostriana.dam.VibeCoding02.controller;

import com.salesianostriana.dam.VibeCoding02.model.Pelicula;
import com.salesianostriana.dam.VibeCoding02.service.PeliculaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/peliculas")
public class PeliculaController {
    private PeliculaService service;

    //Este es el endpoirnt publico
    @GetMapping("/publicas")
    public List<Pelicula> getPeliculasPublicas() {
        return service.obtenerTodasLasPeliculas();
    }

    //Este el privado
    @GetMapping("/privadas")
    public List<Pelicula> misPeliculas() {
        return service.obtenerTodasLasPeliculas();
    }

    @GetMapping("/privadas")
    public Pelicula anadirPelicula(@RequestBody Pelicula pelicula) {
        return service.guardarPelicula(pelicula);
    }

}
