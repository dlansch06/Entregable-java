package com.streamflix.model;

import java.util.Objects;

public class Pelicula {
    private int peliculaId;
    private String titulo;
    private String genero;
    private int anoLanzamiento;
    private String director;

    public Pelicula(int peliculaId, String titulo, String genero, int anoLanzamiento, String director) {
        this.peliculaId = peliculaId;
        this.titulo = titulo;
        this.genero = genero;
        this.anoLanzamiento = anoLanzamiento;
        this.director = director;
    }

    public int getPeliculaId() {
        return peliculaId;
    }

    public void setPeliculaId(int peliculaId) {
        this.peliculaId = peliculaId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnoLanzamiento() {
        return anoLanzamiento;
    }

    public void setAnoLanzamiento(int anoLanzamiento) {
        this.anoLanzamiento = anoLanzamiento;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pelicula pelicula = (Pelicula) o;
        return peliculaId == pelicula.peliculaId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(peliculaId);
    }
}