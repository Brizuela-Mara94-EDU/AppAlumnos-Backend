package com.taw.appalumno.sesiones;

import com.taw.appalumno.entidades.Carrera;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

// --- ¡NUEVAS IMPORTACIONES NECESARIAS! ---
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

/**
 *
 * @author brizu
 */
@Stateless
public class CarreraFacade extends AbstractFacade<Carrera> {

    @PersistenceContext(unitName = "com.taw_AppAlumno_war_1.0-SNAPSHOTPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CarreraFacade() {
        super(Carrera.class);
    }
    
    // --- ¡NUEVO MÉTODO AGREGADO! ---
    /**
     * Busca una Carrera usando solo su ID, gracias a la NamedQuery
     * (Asumiendo que Carrera.java tiene @NamedQuery(name = "Carrera.findByIdcarrera", ...))
     * @param idcarrera El ID de la carrera a buscar.
     * @return El objeto Carrera, o null si no se encuentra.
     */
    public Carrera findById(int idcarrera) {
        try {
            // Usamos la NamedQuery que ya existe en tu Carrera.java
            TypedQuery<Carrera> query = em.createNamedQuery("Carrera.findByIdcarrera", Carrera.class);
            query.setParameter("idcarrera", idcarrera);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null; // Devuelve null si no la encuentra
        }
    }
}