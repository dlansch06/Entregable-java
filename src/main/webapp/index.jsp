<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.streamflix.ia.ArbolDecision.Pelicula" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>StreamFlix | Dashboard Principal</title>
    
    <style>
        body {
            background-color: #141414; 
            color: #E5E5E5; 
            font-family: 'Helvetica Neue', Helvetica, Arial, sans-serif;
            margin: 0;
            padding: 0;
            overflow-x: hidden;
        }

        .header {
            background-color: #000000;
            padding: 20px 50px;
            font-size: 24px;
            color: #E50914;
            font-weight: bold;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.5);
        }
        .header > div {
            display: flex;
            align-items: center;
        }
        .user-info {
            color: white;
            font-size: 16px;
            font-weight: normal;
        }

        .btn-ia {
            display: inline-block;
            padding: 10px 15px;
            margin-right: 20px; 
            background-color: #007bff; /* Color azul para destacar la IA/Análisis */
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-size: 16px;
            font-weight: bold;
            transition: background-color 0.2s;
        }
        .btn-ia:hover {
            background-color: #0056b3;
        }

        /* Contenido principal */
        .content {
            padding: 20px 50px;
        }
        .section-title {
            font-size: 24px;
            font-weight: bold;
            margin-top: 30px;
            margin-bottom: 15px;
            border-left: 5px solid #E50914;
            padding-left: 10px;
        }
        
        /* Lista de películas (Row) */
        .movie-list {
            display: flex;
            overflow-x: scroll; 
            padding-bottom: 20px;
            -ms-overflow-style: none;
            scrollbar-width: none;
        }
        .movie-list::-webkit-scrollbar {
            display: none;
        }

        /* Tarjeta de Película */
        .movie-card {
            background-color: #222222;
            border-radius: 5px;
            width: 280px; 
            height: 380px; 
            margin-right: 15px;
            flex-shrink: 0;
            position: relative;
            transition: transform 0.3s, box-shadow 0.3s;
            overflow: hidden;
            border: 1px solid #333;
        }
        .movie-card:hover {
            transform: scale(1.08); 
            box-shadow: 0 0 15px rgba(229, 9, 20, 0.7);
            z-index: 10;
        }
        
        /* Información y Botones */
        .movie-overlay {
            position: absolute;
            bottom: 0;
            left: 0;
            right: 0;
            background: linear-gradient(to top, rgba(0, 0, 0, 0.9) 0%, rgba(0, 0, 0, 0.3) 100%);
            padding: 15px;
        }
        .movie-title {
            font-weight: bold;
            margin: 0;
            font-size: 16px;
        }
        .movie-genre {
            margin: 5px 0 10px 0;
            font-size: 13px;
            color: #AAAAAA;
        }

        /* Estilo del Botón de acción */
        .btn-play {
            display: inline-block;
            padding: 8px 15px;
            background-color: #E50914; /* Rojo principal */
            color: white;
            text-decoration: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: bold;
            transition: background-color 0.2s;
            cursor: pointer;
            border: none;
        }
        .btn-play:hover {
            background-color: #F40A18;
        }
    </style>
</head>
<body>
    
    <%
        // NOTA: Estas listas deben ser llenadas por un Servlet que redireccione aquí,
        // o por el Servlet principal de recomendaciones si usas un patrón MVC.
        
        // Simulación de listas para evitar errores si el Servlet aún no ha pasado datos:
        List<Pelicula> recomendaciones = (List<Pelicula>) request.getAttribute("recomendaciones");
        List<Pelicula> vistas = (List<Pelicula>) request.getAttribute("vistas");
        
        if (recomendaciones == null) {
            recomendaciones = new ArrayList<>();
            // Agrega algunas películas de ejemplo para el primer vistazo
            recomendaciones.add(new Pelicula("El Código Enigma", "Misterio", 2021, "A. Lopez"));
            recomendaciones.add(new Pelicula("Frontera Final", "Ciencia Ficción", 2024, "B. Perez"));
        }
        if (vistas == null) {
            vistas = new ArrayList<>();
            vistas.add(new Pelicula("Viaje a Saturno", "Aventura", 2018, "C. Diaz"));
        }
    %>
    
    <div class="header">
        <span>STREAMFLIX</span>
        <div>
            <a href="PrediccionServlet" class="btn-ia">
                📊 Resultados Predicción IA
            </a>
            <span class="user-info">
                <% 
                    // Muestra el nombre de usuario
                    String usuario = (String) request.getAttribute("usuario");
                    if (usuario == null) usuario = "Invitado";
                    out.print("Bienvenido, " + usuario);
                %>
            </span>
        </div>
    </div>

    <div class="content">

        <div class="section-title">✨ Recomendaciones personalizadas para ti (Powered by AI)</div>
        <div class="movie-list">
            
            <% 
                // Scriptlet para iterar sobre las recomendaciones
                for (Pelicula pelicula : recomendaciones) {
            %>
                        <div class="movie-card">
                            <div class="movie-overlay">
                                <p class="movie-title"><%= pelicula.getTitulo() %></p>
                                <p class="movie-genre">G: <%= pelicula.getGenero() %> | Dir: <%= pelicula.getDirector() %></p>
                                <button class="btn-play">▶ Ver Ahora</button>
                            </div>
                        </div>
            <%
                }
            %>
            
        </div>
        
        <div class="section-title">🎬 Ver de nuevo (Títulos que te encantaron)</div>
        <div class="movie-list">
            <% 
                for (Pelicula pelicula : vistas) {
            %>
                        <div class="movie-card">
                            <div class="movie-overlay">
                                <p class="movie-title"><%= pelicula.getTitulo() %></p>
                                <p class="movie-genre">G: <%= pelicula.getGenero() %> | Año: <%= pelicula.getAnoLanzamiento() %></p>
                                <button class="btn-play">▶ Ver de Nuevo</button>
                            </div>
                        </div>
            <%
                }
            %>
        </div>
        
        <div class="section-title"> Títulos en Tendencia (Sistema Básico)</div>
        <div class="movie-list">
            <div class="movie-card">
                <div class="movie-overlay">
                    <p class="movie-title">Odisea Espacial</p>
                    <p class="movie-genre">Ciencia Ficción - 2024</p>
                    <button class="btn-play">▶ Ver Ahora</button>
                </div>
            </div>
             <div class="movie-card">
                <div class="movie-overlay">
                    <p class="movie-title">Susurros del Tiempo</p>
                    <p class="movie-genre">Drama - 2022</p>
                    <button class="btn-play">▶ Ver Ahora</button>
                </div>
            </div>
            <div class="movie-card">
                <div class="movie-overlay">
                    <p class="movie-title">Crimen en la Noche</p>
                    <p class="movie-genre">Misterio - 2023</p>
                    <button class="btn-play">▶ Ver Ahora</button>
                </div>
            </div>
        </div>

    </div>
</body>
</html>