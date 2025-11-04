/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taw.appalumno.entidades;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author brizu
 */
@Embeddable
public class ExamenPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Column(name = "alumno_idalumno")
    private int alumnoIdalumno;
    @Basic(optional = false)
    @NotNull
    @Column(name = "alumno_carrera_idcarrera")
    private int alumnoCarreraIdcarrera;
    @Basic(optional = false)
    @NotNull
    @Column(name = "alumno_carrera_facultad_idfacultad")
    private int alumnoCarreraFacultadIdfacultad;

    public ExamenPK() {
    }

    public ExamenPK(Date fecha, int alumnoIdalumno, int alumnoCarreraIdcarrera, int alumnoCarreraFacultadIdfacultad) {
        this.fecha = fecha;
        this.alumnoIdalumno = alumnoIdalumno;
        this.alumnoCarreraIdcarrera = alumnoCarreraIdcarrera;
        this.alumnoCarreraFacultadIdfacultad = alumnoCarreraFacultadIdfacultad;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getAlumnoIdalumno() {
        return alumnoIdalumno;
    }

    public void setAlumnoIdalumno(int alumnoIdalumno) {
        this.alumnoIdalumno = alumnoIdalumno;
    }

    public int getAlumnoCarreraIdcarrera() {
        return alumnoCarreraIdcarrera;
    }

    public void setAlumnoCarreraIdcarrera(int alumnoCarreraIdcarrera) {
        this.alumnoCarreraIdcarrera = alumnoCarreraIdcarrera;
    }

    public int getAlumnoCarreraFacultadIdfacultad() {
        return alumnoCarreraFacultadIdfacultad;
    }

    public void setAlumnoCarreraFacultadIdfacultad(int alumnoCarreraFacultadIdfacultad) {
        this.alumnoCarreraFacultadIdfacultad = alumnoCarreraFacultadIdfacultad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (fecha != null ? fecha.hashCode() : 0);
        hash += (int) alumnoIdalumno;
        hash += (int) alumnoCarreraIdcarrera;
        hash += (int) alumnoCarreraFacultadIdfacultad;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ExamenPK)) {
            return false;
        }
        ExamenPK other = (ExamenPK) object;
        if ((this.fecha == null && other.fecha != null) || (this.fecha != null && !this.fecha.equals(other.fecha))) {
            return false;
        }
        if (this.alumnoIdalumno != other.alumnoIdalumno) {
            return false;
        }
        if (this.alumnoCarreraIdcarrera != other.alumnoCarreraIdcarrera) {
            return false;
        }
        if (this.alumnoCarreraFacultadIdfacultad != other.alumnoCarreraFacultadIdfacultad) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.taw.appalumno.enditades.ExamenPK[ fecha=" + fecha + ", alumnoIdalumno=" + alumnoIdalumno + ", alumnoCarreraIdcarrera=" + alumnoCarreraIdcarrera + ", alumnoCarreraFacultadIdfacultad=" + alumnoCarreraFacultadIdfacultad + " ]";
    }
    
}
