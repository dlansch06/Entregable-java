package com.streamflix.model;

public class Usuario {
    private int usuarioId;
    private String nombre;
    private String preferenciaGenero;

    public Usuario(int usuarioId, String nombre, String preferenciaGenero) {
        this.usuarioId = usuarioId;
        this.nombre = nombre;
        this.preferenciaGenero = preferenciaGenero;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPreferenciaGenero() {
        return preferenciaGenero;
    }

    public void setPreferenciaGenero(String preferenciaGenero) {
        this.preferenciaGenero = preferenciaGenero;
    }
}