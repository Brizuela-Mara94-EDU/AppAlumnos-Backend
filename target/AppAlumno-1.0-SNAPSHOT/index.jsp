<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %> 
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Página Principal</title>
        <style>
            * {
                margin: 0;
                padding: 0;
                box-sizing: border-box;
            }
            
            body {
                font-family: Arial, sans-serif;
                color: #333;
                min-height: 100vh;
                display: flex;
                flex-direction: column;
                justify-content: center;
                align-items: center;
                background-color: #f5f5f5;
                padding: 20px;
            }
            
            h1 {
                color: #6a1b9a;
                border-bottom: 3px solid #6a1b9a;
                padding-bottom: 10px;
                margin-bottom: 30px;
                text-align: center;
            }
            
            nav {
                background-color: white;
                padding: 30px;
                border-radius: 8px;
                box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            }
            
            nav ul {
                list-style: none;
                padding: 0;
                display: flex;
                flex-wrap: wrap;
                justify-content: center;
                gap: 10px;
            }
            
            nav > ul > li {
                position: relative;
            }
            
            nav a {
                color: white;
                background-color: #6a1b9a;
                text-decoration: none;
                padding: 12px 20px;
                border-radius: 4px;
                display: inline-block;
                transition: background-color 0.3s;
                white-space: nowrap;
            }
            
            nav a:hover {
                background-color: #8e24aa;
            }
            
            nav ul ul {
                display: none;
                position: absolute;
                background-color: white;
                border: 2px solid #6a1b9a;
                border-radius: 4px;
                padding: 10px;
                z-index: 1000;
                min-width: 200px;
                top: 100%;
                left: 0;
                margin-top: 5px;
            }
            
            nav ul li:hover ul {
                display: block;
            }
            
            nav ul ul li {
                display: block;
                margin: 5px 0;
            }
            
            nav ul ul li a {
                width: 100%;
                background-color: white;
                color: #6a1b9a;
                border: 1px solid #6a1b9a;
            }
            
            nav ul ul li a:hover {
                background-color: #6a1b9a;
                color: white;
            }
        </style>
    </head>
    <body>
        <h1>Gestión de Alumnos</h1>
        
        <nav>
            <ul>
                <li><a href="Manejador?action=listar">Ver Lista de Alumnos</a></li>
                <li><a href="Manejador?action=irAgregar">Agregar Nuevo Alumno</a></li>
                <li><a href="Manejador?action=listarExamenesJulio">Ver Exámenes de Julio</a></li>
                <li><a href="Manejador?action=alumnosSinExamenes">Alumnos Sin Exámenes (Año Actual)</a></li>
                <li><a href="Manejador?action=docentesMasDeDosMaterias">Docentes con Más de Dos Materias</a></li>
                <li>
                    <a href="#">Facultades</a>
                    <ul>
                        <c:forEach var="facu" items="${facultades}">
                            <li>
                                <a href="Facultad?codigoFacu=${facu.idfacultad}">
                                    ${facu.nombreFac}
                                </a>
                            </li>
                        </c:forEach>
                    </ul>
                </li>
            </ul>
        </nav>
    </body>
</html>