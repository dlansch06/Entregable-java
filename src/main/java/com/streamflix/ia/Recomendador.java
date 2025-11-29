package com.streamflix.ia;

import com.streamflix.model.Pelicula;
import com.streamflix.model.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Recomendador {


    public boolean evaluarConArbolDecision(Usuario usuario, Pelicula pelicula) {
        return pelicula.getGenero().equalsIgnoreCase(usuario.getPreferenciaGenero());
    }

  
    public List<Pelicula> aplicarFiltradoColaborativo(List<Pelicula> peliculasVistasPorSimilares) {
        return peliculasVistasPorSimilares.stream()
                .distinct()
                .limit(2) 
                .collect(Collectors.toList());
    }


    public List<Pelicula> ordenarRecomendacionesRecursivo(List<Pelicula> lista) {
        if (lista == null || lista.size() <= 1) {
            return lista;
        }

        int medio = lista.size() / 2;
        List<Pelicula> izquierda = new ArrayList<>(lista.subList(0, medio));
        List<Pelicula> derecha = new ArrayList<>(lista.subList(medio, lista.size()));

        izquierda = ordenarRecomendacionesRecursivo(izquierda); 
        derecha = ordenarRecomendacionesRecursivo(derecha); 

        return combinarListas(izquierda, derecha);
    }
    
    private List<Pelicula> combinarListas(List<Pelicula> izquierda, List<Pelicula> derecha) {
        List<Pelicula> resultado = new ArrayList<>();
        int i = 0, j = 0;
        while (i < izquierda.size() && j < derecha.size()) {
            if (izquierda.get(i).getTitulo().compareTo(derecha.get(j).getTitulo()) < 0) {
                resultado.add(izquierda.get(i++));
            } else {
                resultado.add(derecha.get(j++));
            }
        }
        while (i < izquierda.size()) {
            resultado.add(izquierda.get(i++));
        }
        while (j < derecha.size()) {
            resultado.add(derecha.get(j++));
        }
        return resultado;
    }
}