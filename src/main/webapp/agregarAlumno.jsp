<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%-- ¡Importante! Agregamos la librería JSTL para usar c:forEach --%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Agregar Alumno</title>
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
            form {
                max-width: 500px;
            }
            table td {
                padding: 8px;
            }
            input[type="text"],
            select {
                width: 100%;
                padding: 8px;
                border: 2px solid #6a1b9a;
                border-radius: 4px;
                font-size: 14px;
            }
            input[type="submit"] {
                background-color: #6a1b9a;
                color: white;
                padding: 10px 20px;
                border: none;
                border-radius: 4px;
                cursor: pointer;
                font-size: 14px;
                transition: background-color 0.3s;
            }
            input[type="submit"]:hover {
                background-color: #8e24aa;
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
            p {
                color: #d32f2f;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <h1>Nuevo Alumno</h1>
        
        <c:if test="${not empty error}">
            <p style="color: red;">${error}</p>
        </c:if>
        
        <form action="Manejador" method="post">
            
            <input type="hidden" name="action" value="agregar">
            
            <table>
                <tr><td>Registro:</td><td><input type="text" name="registro" /></td></tr>
                <tr><td>Nombre:</td><td><input type="text" name="nombre" /></td></tr>
                
                <tr>
                    <td>Carrera:</td>
                    <td>
                        <select name="carrera_id">
                            <c:forEach var="car" items="${listaCarreras}">
                                <option value="${car.carreraPK.idcarrera}">
                                    ${car.nombreCar}
                                </option>
                            </c:forEach>
                        </select>
                    </td>
                </tr>
                </table>
            <input type="submit" value="Crear" />
        </form>
        
        <br>
        <a href="index.jsp">Volver al Inicio</a>
    </body>
</html>