package com.streamflix.controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.streamflix.ia.ArbolDecision.Pelicula;
import com.streamflix.ia.ArbolDecision.Usuario;
import com.streamflix.ia.ArbolDecision;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/PrediccionServlet")
public class PrediccionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        List<String> historial = new ArrayList<>(Arrays.asList(
            "genero_preferido:Accion", 
            "visualizacion_reciente:Reciente" 
        ));
        Usuario usuarioActual = new Usuario("UsuarioIA", historial);

        ArbolDecision arbol = new ArbolDecision(); // Inicializa y entrena el árbol
        List<Pelicula> resultadoPrediccion = arbol.predecir(usuarioActual);

        request.setAttribute("usuario", usuarioActual.getNombre());
        request.setAttribute("historial", historial);
        request.setAttribute("predicciones", resultadoPrediccion);

        request.getRequestDispatcher("prediccion.jsp").forward(request, response);
    }
}