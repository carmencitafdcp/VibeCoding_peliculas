package com.salesianostriana.dam.VibeCoding02.repository;

import com.salesianostriana.dam.VibeCoding02.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
}
