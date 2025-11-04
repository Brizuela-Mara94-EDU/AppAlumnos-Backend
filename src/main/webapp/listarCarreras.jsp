<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Carreras de ${facultad.nombreFac}</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                padding: 20px;
                color: #333;
            }
            h1 {
                color: #6a1b9a;
                border-bottom: 3px solid #6a1b9a;
                padding-bottom: 10px;
                margin-bottom: 20px;
            }
            ul {
                list-style: none;
                padding: 0;
            }
            ul li {
                padding: 10px;
                margin: 5px 0;
                border-left: 4px solid #6a1b9a;
                background-color: #f5f5f5;
            }
            a {
                color: white;
                background-color: #6a1b9a;
                text-decoration: none;
                padding: 10px 15px;
                border-radius: 4px;
                display: inline-block;
                transition: background-color 0.3s;
            }
            a:hover {
                background-color: #8e24aa;
            }
        </style>
    </head>
    <body>
        <h1>Carreras de la Facultad de ${facultad.nombreFac}</h1>
        
        <ul>
            <c:forEach var="carrera" items="${facultad.carreraCollection}">
                <li>
                    ${carrera.nombreCar}
                </li>
            </c:forEach>
            
            <c:if test="${empty facultad.carreraCollection}">
                <li>No hay carreras cargadas para esta facultad.</li>
            </c:if>
        </ul>
        
        <br>
        <a href="index.jsp">Volver al Inicio</a>
    </body>
</html>