<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%-- Asegúrate de usar la URI correcta de JSTL para Jakarta EE 10 --%>
<%@taglib prefix="c" uri="jakarta.tags.core" %> 
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Listado de Alumnos</title>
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
            table {
                width: 100%;
                border-collapse: collapse;
                margin: 20px 0;
            }
            table th {
                background-color: #6a1b9a;
                color: white;
                padding: 12px;
                text-align: left;
            }
            table td {
                padding: 10px 12px;
                border-bottom: 1px solid #ddd;
            }
            table tr:hover {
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
        <h1>Listado de alumnos</h1>
        <table id="lista">
            <thead>
                <tr>
                    <th>Registro</th>
                    <th>Nombre</th>
                    <th>Carrera</th>
                    <th>Facultad</th> </tr>
            </thead>
            <tbody>
                <c:forEach var="a" items="${lista}">
                    <tr>
                        <td>${a.registro} &nbsp; &nbsp;</td>
                        <td>${a.nombre} &nbsp; &nbsp;</td>
                        <td>${a.carrera.nombreCar} &nbsp; &nbsp;</td>
                        
                        <td>${a.carrera.facultad.nombreFac} &nbsp; &nbsp;</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        
        <br>
        <a href="index.jsp">Volver al Inicio</a>
    </body>
</html>