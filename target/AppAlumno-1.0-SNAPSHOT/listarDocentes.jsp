<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Docentes con Más de Dos Materias</title>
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
        <h1>Docentes que Dictan Más de Dos Materias</h1>

        <table>
            <thead>
                <tr>
                    <th>Nombre</th>
                    <th>Cargo</th>
                    <th># Materias</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="doc" items="${docentes}">
                    <tr>
                        <td>${doc.nombre}</td>
                        <td>${doc.cargo}</td>
                        <td>${doc.materiaCollection.size()}</td>
                    </tr>
                </c:forEach>

                <c:if test="${empty docentes}">
                    <tr>
                        <td colspan="3">Ningún docente dicta más de dos materias.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>

        <br>
        <a href="index.jsp">Volver al Inicio</a>
    </body>
</html>