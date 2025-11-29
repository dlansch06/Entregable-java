package com.streamflix.controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.streamflix.ia.Recomendador;
import com.streamflix.model.Pelicula;
import com.streamflix.model.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/recomendacion")
public class RecomendacionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        Usuario usuarioActual = new Usuario(1, "UserA", "Ciencia Ficción");

        List<Pelicula> todasPeliculas = new ArrayList<>();
        todasPeliculas.add(new Pelicula(1, "El Código del Infinito", "Ciencia Ficción", 2023, "Ana Ruiz"));
        todasPeliculas.add(new Pelicula(2, "Susurros del Tiempo", "Drama", 2022, "Carlos Soto"));
        todasPeliculas.add(new Pelicula(3, "La Gran Estafa", "Comedia", 2021, "Elena García"));
        todasPeliculas.add(new Pelicula(4, "Odisea Espacial", "Ciencia Ficción", 2024, "Ana Ruiz"));
        todasPeliculas.add(new Pelicula(5, "Crimen en la Noche", "Misterio", 2023, "Jorge Vidal"));
        
        List<Integer> peliculasVistasPorUsuario = new ArrayList<>();
        peliculasVistasPorUsuario.add(1);
        peliculasVistasPorUsuario.add(4);
        
        List<Pelicula> peliculasSimilaresVieron = new ArrayList<>();
        peliculasSimilaresVieron.add(todasPeliculas.get(0)); // ID 1
        peliculasSimilaresVieron.add(todasPeliculas.get(1)); // ID 2


        Recomendador recomendador = new Recomendador();
        List<Pelicula> recomendaciones = new ArrayList<>();
        
       
        for (Pelicula p : todasPeliculas) {
             if (!peliculasVistasPorUsuario.contains(p.getPeliculaId()) && recomendador.evaluarConArbolDecision(usuarioActual, p)) {
             }
        }

        recomendaciones.add(todasPeliculas.get(4)); // ID 5: Crimen en la Noche (Misterio)
        recomendaciones.add(todasPeliculas.get(2)); // ID 3: La Gran Estafa (Comedia)

        List<Pelicula> colabRecomendaciones = recomendador.aplicarFiltradoColaborativo(peliculasSimilaresVieron);
        for(Pelicula p : colabRecomendaciones) {
            if (!recomendaciones.contains(p)) {
                recomendaciones.add(p);
            }
        }
        
        List<Pelicula> recomendacionesFinalesOrdenadas = recomendador.ordenarRecomendacionesRecursivo(recomendaciones);


        List<Pelicula> vistasYCalificadas = todasPeliculas.stream()
            .filter(p -> peliculasVistasPorUsuario.contains(p.getPeliculaId()))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);

        request.setAttribute("usuario", usuarioActual.getNombre());
        request.setAttribute("vistas", vistasYCalificadas);
        request.setAttribute("recomendaciones", recomendacionesFinalesOrdenadas);
        
        request.getRequestDispatcher("/WEB-INF/vistas/dashboard.jsp").forward(request, response);
    }
}