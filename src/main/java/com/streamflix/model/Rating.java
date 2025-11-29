package com.streamflix.model;

import java.sql.Date;

public class Rating {
    private int ratingId;
    private int usuarioId;
    private int peliculaId;
    private double calificacion;
    private Date fechaVisualizacion;

    public Rating(int ratingId, int usuarioId, int peliculaId, double calificacion, Date fechaVisualizacion) {
        this.ratingId = ratingId;
        this.usuarioId = usuarioId;
        this.peliculaId = peliculaId;
        this.calificacion = calificacion;
        this.fechaVisualizacion = fechaVisualizacion;
    }

    public int getRatingId() {
        return ratingId;
    }

    public void setRatingId(int ratingId) {
        this.ratingId = ratingId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getPeliculaId() {
        return peliculaId;
    }

    public void setPeliculaId(int peliculaId) {
        this.peliculaId = peliculaId;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public Date getFechaVisualizacion() {
        return fechaVisualizacion;
    }

    public void setFechaVisualizacion(Date fechaVisualizacion) {
        this.fechaVisualizacion = fechaVisualizacion;
    }
}