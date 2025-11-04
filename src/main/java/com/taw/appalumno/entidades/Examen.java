/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taw.appalumno.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author brizu
 */
@Entity
@Table(name = "examen")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Examen.findAll", query = "SELECT e FROM Examen e"),
    @NamedQuery(name = "Examen.findByFecha", query = "SELECT e FROM Examen e WHERE e.examenPK.fecha = :fecha"),
    @NamedQuery(name = "Examen.findByNota", query = "SELECT e FROM Examen e WHERE e.nota = :nota"),
    @NamedQuery(name = "Examen.findByAlumnoIdalumno", query = "SELECT e FROM Examen e WHERE e.examenPK.alumnoIdalumno = :alumnoIdalumno"),
    @NamedQuery(name = "Examen.findByAlumnoCarreraIdcarrera", query = "SELECT e FROM Examen e WHERE e.examenPK.alumnoCarreraIdcarrera = :alumnoCarreraIdcarrera"),
    @NamedQuery(name = "Examen.findByAlumnoCarreraFacultadIdfacultad", query = "SELECT e FROM Examen e WHERE e.examenPK.alumnoCarreraFacultadIdfacultad = :alumnoCarreraFacultadIdfacultad")})
public class Examen implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected ExamenPK examenPK;
    @Column(name = "nota")
    private Integer nota;
    @JoinColumns({
        @JoinColumn(name = "alumno_idalumno", referencedColumnName = "idalumno", insertable = false, updatable = false),
        @JoinColumn(name = "alumno_carrera_idcarrera", referencedColumnName = "carrera_idcarrera", insertable = false, updatable = false),
        @JoinColumn(name = "alumno_carrera_facultad_idfacultad", referencedColumnName = "carrera_facultad_idfacultad", insertable = false, updatable = false)})
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Alumno alumno;
    @JoinColumn(name = "materia_idmateria", referencedColumnName = "idmateria")
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Materia materiaIdmateria;

    public Examen() {
    }

    public Examen(ExamenPK examenPK) {
        this.examenPK = examenPK;
    }

    public Examen(Date fecha, int alumnoIdalumno, int alumnoCarreraIdcarrera, int alumnoCarreraFacultadIdfacultad) {
        this.examenPK = new ExamenPK(fecha, alumnoIdalumno, alumnoCarreraIdcarrera, alumnoCarreraFacultadIdfacultad);
    }

    public ExamenPK getExamenPK() {
        return examenPK;
    }

    public void setExamenPK(ExamenPK examenPK) {
        this.examenPK = examenPK;
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Materia getMateriaIdmateria() {
        return materiaIdmateria;
    }

    public void setMateriaIdmateria(Materia materiaIdmateria) {
        this.materiaIdmateria = materiaIdmateria;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (examenPK != null ? examenPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Examen)) {
            return false;
        }
        Examen other = (Examen) object;
        if ((this.examenPK == null && other.examenPK != null) || (this.examenPK != null && !this.examenPK.equals(other.examenPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.taw.appalumno.enditades.Examen[ examenPK=" + examenPK + " ]";
    }
    
}
