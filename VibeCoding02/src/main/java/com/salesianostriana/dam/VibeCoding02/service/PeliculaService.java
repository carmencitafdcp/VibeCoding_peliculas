package com.salesianostriana.dam.VibeCoding02.service;

import com.salesianostriana.dam.VibeCoding02.model.Pelicula;
import com.salesianostriana.dam.VibeCoding02.repository.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {
    private PeliculaRepository repository;

    public List<Pelicula> obtenerTodasLasPeliculas() {
        return repository.findAll();
    }

    public Pelicula guardarPelicula(Pelicula pelicula) {
        return repository.save(pelicula);
    }
}
