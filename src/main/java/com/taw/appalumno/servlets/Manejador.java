package com.taw.appalumno.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.ejb.EJB;
import java.util.List;
import com.taw.appalumno.sesiones.AlumnoFacade;
import com.taw.appalumno.sesiones.CarreraFacade;
import com.taw.appalumno.sesiones.FacultadFacade;
import com.taw.appalumno.sesiones.ExamenFacade;
import com.taw.appalumno.sesiones.DocenteFacade;

import com.taw.appalumno.entidades.Alumno;
import com.taw.appalumno.entidades.AlumnoPK;
import com.taw.appalumno.entidades.Carrera;
import com.taw.appalumno.entidades.Facultad;
import com.taw.appalumno.entidades.Examen;
import com.taw.appalumno.entidades.Docente;

@WebServlet(name = "Manejador", loadOnStartup = 1, urlPatterns = {"/Manejador", "/Facultad"})
public class Manejador extends HttpServlet {

    @EJB
    private AlumnoFacade alumnoF;

    @EJB
    private CarreraFacade carreraF;

    @EJB
    private FacultadFacade facuF;

    @EJB
    private ExamenFacade examenF;

    @EJB
    private DocenteFacade docenteF;

    @Override
    public void init() throws ServletException {
        getServletContext().setAttribute("facultades", facuF.findAll());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getServletPath();
        String url = "index.jsp";

        if (action.equals("/Manejador")) {
            String paramAction = request.getParameter("action");
            if (paramAction == null) {
                action = "/Listar";
            } else {
                action = "/" + Character.toUpperCase(paramAction.charAt(0)) + paramAction.substring(1);
            }
        }

        switch (action) {
            case "/Listar":
                List<Alumno> listaAlumnos = alumnoF.findAll();
                request.setAttribute("lista", listaAlumnos);
                url = "listarAlumnos.jsp";
                break;

            case "/IrAgregar":
                List<Carrera> todasLasCarreras = carreraF.findAll();
                request.setAttribute("listaCarreras", todasLasCarreras);
                url = "agregarAlumno.jsp";
                break;

            case "/Facultad":
                Integer nroFacultad = Integer.parseInt(request.getParameter("codigoFacu"));
                Facultad miFacu = facuF.find(nroFacultad);
                request.setAttribute("facultad", miFacu);
                url = "listarCarreras.jsp";
                break;

            case "/ListarExamenesJulio":
                List<Examen> examenesJulio = examenF.findExamenesJulio();
                request.setAttribute("examenesJulio", examenesJulio);
                url = "listarExamenesJulio.jsp";
                break;

            case "/AlumnosSinExamenes":
                List<Alumno> alumnosSinRendir = alumnoF.findAlumnosSinExamenes();
                request.setAttribute("alumnosSinExamenes", alumnosSinRendir);
                url = "listarAlumnosSinExamenes.jsp";
                break;

            case "/DocentesMasDeDosMaterias":
                List<Docente> docentes = docenteF.findDocentesMasDeDosMaterias();
                request.setAttribute("docentes", docentes);
                url = "listarDocentes.jsp";
                break;
        }

        request.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("agregar".equals(action)) {

            try {
                String registro = request.getParameter("registro");
                String nombre = request.getParameter("nombre");
                String carreraIdStr = request.getParameter("carrera_id");

                int carreraId = Integer.parseInt(carreraIdStr);
                Carrera carrera = carreraF.findById(carreraId);

                if (carrera == null) {
                    request.setAttribute("error", "Error: La Carrera con ID " + carreraId + " no existe.");
                    request.setAttribute("listaCarreras", carreraF.findAll());
                    request.getRequestDispatcher("agregarAlumno.jsp").forward(request, response);
                    return;
                }

                int nuevoIdAlumno = (int) alumnoF.count() + 1;
                Facultad facu = carrera.getFacultad();

                if (facu == null) {
                    request.setAttribute("error", "Error: La Carrera '" + carrera.getNombreCar() + "' no tiene una facultad asignada.");
                    request.setAttribute("listaCarreras", carreraF.findAll());
                    request.getRequestDispatcher("agregarAlumno.jsp").forward(request, response);
                    return;
                }

                int facultadId = facu.getIdfacultad();

                AlumnoPK pk = new AlumnoPK(nuevoIdAlumno, carreraId, facultadId);
                Alumno nuevoAlumno = new Alumno(pk);
                nuevoAlumno.setRegistro(registro);
                nuevoAlumno.setNombre(nombre);
                nuevoAlumno.setCarrera(carrera);

                alumnoF.create(nuevoAlumno);

                response.sendRedirect("Manejador?action=listar");

            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Error inesperado al crear: " + e.getMessage());
                request.setAttribute("listaCarreras", carreraF.findAll());
                request.getRequestDispatcher("agregarAlumno.jsp").forward(request, response);
            }

        } else {
            doGet(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Servlet Manejador que controla el flujo de Alumnos";
    }
}
