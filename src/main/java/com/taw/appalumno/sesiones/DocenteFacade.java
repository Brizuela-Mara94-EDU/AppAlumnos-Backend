package com.taw.appalumno.sesiones;

import com.taw.appalumno.entidades.Docente;
// Importaciones necesarias
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.TypedQuery;
import java.util.List;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author brizu
 */
@Stateless
public class DocenteFacade extends AbstractFacade<Docente> {

    @PersistenceContext(unitName = "com.taw_AppAlumno_war_1.0-SNAPSHOTPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public DocenteFacade() {
        super(Docente.class);
    }

    // --- MÉTODO CORREGIDO A JPQL STRING (EJERCICIO 6.3) ---
    /**
     * Muestra los Docentes que dictan más de dos materias.
     * Usamos JPQL String (más estable que Criteria para GROUP BY/HAVING).
     */
    public List<Docente> findDocentesMasDeDosMaterias() {
        EntityManager em = getEntityManager();
        
        // JPQL: SELECT d FROM Docente d JOIN d.materiaCollection m GROUP BY d HAVING COUNT(m) > 2
        // Esto filtra docentes que tienen más de dos filas en la tabla de unión.
        TypedQuery<Docente> query = em.createQuery(
            "SELECT d FROM Docente d JOIN d.materiaCollection m GROUP BY d HAVING COUNT(m) > 2", 
            Docente.class
        );
        
        return query.getResultList();
    }
}