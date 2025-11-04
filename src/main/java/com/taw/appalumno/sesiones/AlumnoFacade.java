package com.taw.appalumno.sesiones;

import com.taw.appalumno.entidades.Alumno;
import com.taw.appalumno.entidades.Examen; // Necesario para la subconsulta
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

// --- Importaciones necesarias para JPQL/Criteria ---
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import jakarta.persistence.TypedQuery;
import java.util.Calendar;
import java.util.List;

/**
 *
 * @author brizu
 */
@Stateless
public class AlumnoFacade extends AbstractFacade<Alumno> {

    @PersistenceContext(unitName = "com.taw_AppAlumno_war_1.0-SNAPSHOTPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public AlumnoFacade() {
        super(Alumno.class);
    }
    
    // --- MÉTODO PARA EJERCICIO 6.2 (ALUMNOS SIN EXÁMENES) ---
    
    /**
     * Ejercicio 6.2: Lista los alumnos que no tienen exámenes registrados en el año en curso.
     * Implementado usando Subconsulta con NOT EXISTS en la API Criteria.
     */
    public List<Alumno> findAlumnosSinExamenes() {
        // 1. Obtener el año actual para el filtro
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);

        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        
        // 2. Consulta principal: SELECT a FROM Alumno a
        jakarta.persistence.criteria.CriteriaQuery cq = cb.createQuery();
        Root<Alumno> a = cq.from(Alumno.class);
        cq.select(a);

        // 3. Subconsulta: SELECT COUNT(e) FROM Examen e
        Subquery<Long> subquery = cq.subquery(Long.class);
        Root<Examen> e = subquery.from(Examen.class);
        subquery.select(cb.count(e));

        // 4. Filtros de la Subconsulta
        // 4a. Correlación: e.alumno = a (Examen asociado al alumno principal)
        jakarta.persistence.criteria.Predicate examenDelAlumno = cb.equal(e.get("alumno"), a);
        
        // 4b. Filtro de año: WHERE YEAR(e.examenPK.fecha) = currentYear
        // (Acceso a la fecha a través del examenPK, como se corrigió antes)
        jakarta.persistence.criteria.Predicate examenEnAnioActual = cb.equal(
            cb.function("YEAR", Integer.class, e.get("examenPK").get("fecha")), 
            currentYear
        );

        // 5. Clausula WHERE de la Subconsulta: WHERE examenDelAlumno AND examenEnAnioActual
        subquery.where(cb.and(examenDelAlumno, examenEnAnioActual));

        // 6. Consulta Principal: WHERE NOT EXISTS (Subconsulta)
        cq.where(cb.not(cb.exists(subquery)));

        // 7. Ejecutar y retornar
        return em.createQuery(cq).getResultList();
    }
}