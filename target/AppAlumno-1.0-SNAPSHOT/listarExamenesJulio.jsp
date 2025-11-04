<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Exámenes de Julio</title>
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
        <h1>Mesas de Examen (Turno Julio)</h1>

        <table>
            <thead>
                <tr>
                    <th>Nombre del Alumno</th>
                    <th>Nota Obtenida</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="ex" items="${examenesJulio}">
                    <tr>
                        <td>${ex.alumno.nombre}</td>
                        <td>${ex.nota}</td>
                    </tr>
                </c:forEach>

                <c:if test="${empty examenesJulio}">
                    <tr>
                        <td colspan="2">No se encontraron exámenes en el turno de Julio.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>

        <br>
        <a href="index.jsp">Volver al Inicio</a>
    </body>
</html>