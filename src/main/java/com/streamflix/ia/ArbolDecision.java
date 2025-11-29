package com.streamflix.ia;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class ArbolDecision {
    
    public static class Pelicula {
        private String titulo;
        private String genero;
        private int anoLanzamiento;
        private String director;

        public Pelicula(String titulo, String genero, int anoLanzamiento, String director) {
            this.titulo = titulo;
            this.genero = genero;
            this.anoLanzamiento = anoLanzamiento;
            this.director = director;
        }

        public String getTitulo() { return titulo; }
        public String getGenero() { return genero; }
        public String getDirector() { return director; }
        public int getAnoLanzamiento() { return anoLanzamiento; }
    }

    public static class Usuario {
        private String nombre;
        private List<String> historialPreferencias; 

        public Usuario(String nombre, List<String> historialPreferencias) {
            this.nombre = nombre;
            this.historialPreferencias = historialPreferencias;
        }

        public String getNombre() { return nombre; }
        public List<String> getHistorialPreferencias() { return historialPreferencias; }
    }
    
    private static class Nodo {
        private String atributoDecision;
        private String valorDivision;
        private List<Pelicula> peliculasRecomendadas;
        private List<Nodo> hijos; 
        
        public Nodo() {}

        public String getAtributoDecision() { return atributoDecision; }
        public void setAtributoDecision(String atributoDecision) { this.atributoDecision = atributoDecision; }
        public String getValorDivision() { return valorDivision; }
        public void setValorDivision(String valorDivision) { this.valorDivision = valorDivision; }
        public List<Pelicula> getPeliculasRecomendadas() { return peliculasRecomendadas; }
        public void setPeliculasRecomendadas(List<Pelicula> peliculasRecomendadas) { this.peliculasRecomendadas = peliculasRecomendadas; }
        public List<Nodo> getHijos() { return hijos; }
        public void setHijos(List<Nodo> hijos) { this.hijos = hijos; }
        
        public boolean esHoja() {
            return hijos == null || hijos.isEmpty();
        }
    }

    private Nodo raiz;

    public ArbolDecision() {
        entrenarArbol(); 
    }
    
    private void entrenarArbol() {
        raiz = new Nodo();
        raiz.setAtributoDecision("genero_preferido");
        raiz.setHijos(new ArrayList<>());

        Nodo nodoAccion = new Nodo();
        nodoAccion.setValorDivision("Accion");
        nodoAccion.setHijos(new ArrayList<>());

        Nodo nodoRecienteAccion = new Nodo();
        nodoRecienteAccion.setAtributoDecision("visualizacion_reciente");
        nodoRecienteAccion.setHijos(new ArrayList<>());
        
        Nodo hojaMaxPrioridad = new Nodo();
        hojaMaxPrioridad.setValorDivision("Reciente");
        hojaMaxPrioridad.setPeliculasRecomendadas(Arrays.asList(
            new Pelicula("Guardianes Galácticos", "Accion", 2024, "J. Smith"),
            new Pelicula("Furia en la Ciudad", "Accion", 2023, "L. Jones")
        ));
        nodoRecienteAccion.getHijos().add(hojaMaxPrioridad);
        
        Nodo hojaBajaPrioridad = new Nodo();
        hojaBajaPrioridad.setValorDivision("Antigua");
        hojaBajaPrioridad.setPeliculasRecomendadas(Arrays.asList(
            new Pelicula("Viejos Guerreros", "Accion", 2005, "T. Miller")
        ));
        nodoRecienteAccion.getHijos().add(hojaBajaPrioridad);

        nodoAccion.getHijos().add(nodoRecienteAccion);
        raiz.getHijos().add(nodoAccion);

        Nodo nodoDrama = new Nodo();
        nodoDrama.setValorDivision("Drama");
        Nodo hojaDrama = new Nodo();
        hojaDrama.setPeliculasRecomendadas(Arrays.asList(
            new Pelicula("El Lado Oscuro del Alma", "Drama", 2020, "M. Perez")
        ));
        nodoDrama.setHijos(new ArrayList<>(Arrays.asList(hojaDrama)));
        raiz.getHijos().add(nodoDrama);
        
        Nodo nodoOtro = new Nodo();
        nodoOtro.setValorDivision("Otro");
        Nodo hojaOtro = new Nodo();
        hojaOtro.setPeliculasRecomendadas(Arrays.asList(
            new Pelicula("Documental de Vida Salvaje", "Documental", 2024, "S. King")
        ));
        nodoOtro.setHijos(new ArrayList<>(Arrays.asList(hojaOtro)));
        raiz.getHijos().add(nodoOtro);
    }

    public List<Pelicula> predecir(Usuario usuario) {
        if (raiz == null) return null;
        
        List<String> historialUsuario = usuario.getHistorialPreferencias();
        
        return recorrerArbolRecursivo(raiz, historialUsuario);
    }
    
    private List<Pelicula> recorrerArbolRecursivo(Nodo nodoActual, List<String> historialUsuario) {
        if (nodoActual.esHoja()) {
            return nodoActual.getPeliculasRecomendadas();
        }

        // CORRECCIÓN: Si getAtributoDecision es nulo, significa que estamos en un nodo de división
        // y la decisión ya fue tomada por el nodo padre. Simplemente recursamos al siguiente nivel
        // (asumiendo que solo hay un camino de división en la estructura actual).
        if (nodoActual.getAtributoDecision() == null) {
             if (nodoActual.getHijos() != null && !nodoActual.getHijos().isEmpty()) {
                 // Recursamos al primer hijo, que debe ser el siguiente nodo de decisión.
                 return recorrerArbolRecursivo(nodoActual.getHijos().get(0), historialUsuario);
             }
             return null;
        }

        // Si getAtributoDecision NO es nulo, este es un NODO DE DECISIÓN, y procedemos a evaluar el historial.
        String atributo = nodoActual.getAtributoDecision();
        String valorBuscado = obtenerValorDeHistorial(atributo, historialUsuario);

        for (Nodo hijo : nodoActual.getHijos()) {
            if (hijo.getValorDivision() != null && hijo.getValorDivision().equals(valorBuscado)) {
                return recorrerArbolRecursivo(hijo, historialUsuario); 
            }
        }
        
        // Fallback: Si no hay match específico, busca la rama "Otro"
        for (Nodo hijo : nodoActual.getHijos()) {
            if (hijo.getValorDivision() != null && hijo.getValorDivision().equals("Otro")) {
                return recorrerArbolRecursivo(hijo, historialUsuario);
            }
        }
        
        return null;
    }
    
    private String obtenerValorDeHistorial(String atributo, List<String> historial) {
        for (String pref : historial) {
            if (pref.startsWith(atributo + ":")) {
                return pref.split(":")[1]; 
            }
        }
        return "Otro"; 
    }
}