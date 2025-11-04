package com.taw.appalumno.sesiones;

import com.taw.appalumno.entidades.Examen;
import com.taw.appalumno.entidades.Alumno;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import java.util.Calendar;
import java.util.List;

@Stateless
public class ExamenFacade extends AbstractFacade<Examen> {

    @PersistenceContext(unitName = "com.taw_AppAlumno_war_1.0-SNAPSHOTPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ExamenFacade() {
        super(Examen.class);
    }

    public List<Examen> findExamenesJulio() {
        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Examen> cq = cb.createQuery(Examen.class);
        Root<Examen> e = cq.from(Examen.class);

        cq.select(e)
          .where(
            cb.equal(
              cb.function("MONTH", Integer.class, e.get("examenPK").get("fecha")),
              7
            )
          );

        return em.createQuery(cq).getResultList();
    }

    // Alumnos sin exámenes en el año actual
    public List<Alumno> findAlumnosSinExamenes() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);

        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Alumno> cq = cb.createQuery(Alumno.class);
        Root<Alumno> a = cq.from(Alumno.class);
        cq.select(a);

        Subquery<Long> sub = cq.subquery(Long.class);
        Root<Examen> e = sub.from(Examen.class);
        sub.select(cb.count(e));

        sub.where(
            cb.and(
                cb.equal(e.get("alumno"), a),
                cb.equal(
                  cb.function("YEAR", Integer.class, e.get("examenPK").get("fecha")),
                  currentYear
                )
            )
        );

        cq.where(cb.not(cb.exists(sub)));

        return em.createQuery(cq).getResultList();
    }
}
