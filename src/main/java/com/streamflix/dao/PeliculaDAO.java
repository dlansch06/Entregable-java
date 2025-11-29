package com.streamflix.dao;

import com.streamflix.model.Pelicula;
import java.util.ArrayList;
import java.util.List;

public class PeliculaDAO {
    
    

    public List<Pelicula> obtenerTodasLasPeliculas() {
        List<Pelicula> peliculas = new ArrayList<>();
        
        peliculas.add(new Pelicula(1, "El Código del Infinito", "Ciencia Ficción", 2023, "Ana Ruiz"));
        peliculas.add(new Pelicula(2, "Susurros del Tiempo", "Drama", 2022, "Carlos Soto"));
        peliculas.add(new Pelicula(3, "La Gran Estafa", "Comedia", 2021, "Elena García"));
        peliculas.add(new Pelicula(4, "Odisea Espacial", "Ciencia Ficción", 2024, "Ana Ruiz"));
        peliculas.add(new Pelicula(5, "Crimen en la Noche", "Misterio", 2023, "Jorge Vidal"));
        
        return peliculas;
    }
}