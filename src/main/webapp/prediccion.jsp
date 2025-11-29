<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.streamflix.ia.ArbolDecision.Pelicula" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>StreamFlix | Resultados de Predicción IA</title>
    <style>
        body { 
            background-color: #141414; 
            color: #E5E5E5; 
            font-family: 'Helvetica Neue', Helvetica, Arial, sans-serif; 
            margin: 0; 
            padding: 0; 
        }
        .header { 
            background-color: #000000; 
            padding: 20px 50px; 
            font-size: 24px; 
            color: #E50914; 
            font-weight: bold; 
        }
        .content { 
            padding: 20px 50px; 
        }
        .section-title { 
            font-size: 24px; 
            font-weight: bold; 
            margin-top: 30px; 
            margin-bottom: 15px; 
            border-left: 5px solid #007bff; /* Color IA */
            padding-left: 10px; 
        }
        .btn-back { 
            display: inline-block; 
            padding: 10px 15px; 
            background-color: #555; 
            color: white; 
            text-decoration: none; 
            border-radius: 5px; 
            font-size: 16px; 
            margin-bottom: 20px; 
            transition: background-color 0.2s;
        }
        .btn-back:hover {
            background-color: #777;
        }
        .analysis-box { 
            background-color: #222; 
            padding: 20px; 
            border-radius: 8px; 
            margin-bottom: 20px; 
            border: 1px solid #007bff;
        }
        .analysis-box h3 { 
            color: #007bff; 
            margin-top: 0; 
            border-bottom: 1px solid #333;
            padding-bottom: 10px;
        }
        .result-list { 
            list-style: none; 
            padding: 0; 
        }
        .result-list li { 
            background-color: #333; 
            padding: 12px; 
            border-radius: 5px; 
            margin-bottom: 8px; 
            border-left: 3px solid #E50914; /* Rojo de StreamFlix */
            font-size: 15px;
        }
    </style>
</head>
<body>
    
    <%
        // 1. Obtener los datos pasados por el PrediccionServlet
        String usuario = (String) request.getAttribute("usuario");
        // Historial es una lista de Strings con el formato "atributo:valor"
        List<String> historial = (List<String>) request.getAttribute("historial");
        // Predicciones es la lista de Peliculas que resultó del recorrido del Árbol
        List<Pelicula> predicciones = (List<Pelicula>) request.getAttribute("predicciones");
    %>

    <div class="header">
        <span>STREAMFLIX - Análisis de IA</span>
    </div>

    <div class="content">
        <a href="index.jsp" class="btn-back">← Volver al Dashboard</a>

        <div class="section-title">📊 Análisis de Predicción del Árbol de Decisión</div>

        <div class="analysis-box">
            
            <h3>Usuario Analizado: <%= (usuario != null) ? usuario : "N/A" %></h3>
            
            <p><strong>Historial de Preferencias (Datos de Entrada):</strong></p>
            <ul class="result-list">
                <% 
                    if (historial != null && !historial.isEmpty()) {
                        for (String pref : historial) {
                            out.print("<li>" + pref + "</li>");
                        }
                    } else {
                        out.print("<li style='color: yellow;'>No hay historial de preferencias cargado para el análisis.</li>");
                    }
                %>
            </ul>
            
            <p><strong>Ruta de Decisión del Árbol:</strong></p>
            <p style="color: #007bff; font-weight: bold;">
                El algoritmo de Árbol de Decisión evaluó las características del historial del usuario (ej: Género, Reciente) hasta encontrar una coincidencia en sus nodos terminales.
            </p>
        </div>

        <div class="section-title"> Resultado de la Predicción (Recomendaciones IA)</div>

        <ul class="result-list">
            <% 
                if (predicciones != null && !predicciones.isEmpty()) {
                    for (Pelicula p : predicciones) {
                        out.print("<li><strong>" + p.getTitulo() + "</strong> | Género: " + p.getGenero() + " | Director: " + p.getDirector() + "</li>");
                    }
                } else {
                    out.print("<li style='color: red;'>El Árbol no encontró una ruta de predicción específica (resultado nulo o vacío).</li>");
                }
            %>
        </ul>
    </div>
</body>
</html>