/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taw.appalumno.entidades;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

/**
 *
 * @author brizu
 */
@Embeddable
public class AlumnoPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "idalumno")
    private int idalumno;
    @Basic(optional = false)
    @NotNull
    @Column(name = "carrera_idcarrera")
    private int carreraIdcarrera;
    @Basic(optional = false)
    @NotNull
    @Column(name = "carrera_facultad_idfacultad")
    private int carreraFacultadIdfacultad;

    public AlumnoPK() {
    }

    public AlumnoPK(int idalumno, int carreraIdcarrera, int carreraFacultadIdfacultad) {
        this.idalumno = idalumno;
        this.carreraIdcarrera = carreraIdcarrera;
        this.carreraFacultadIdfacultad = carreraFacultadIdfacultad;
    }

    public int getIdalumno() {
        return idalumno;
    }

    public void setIdalumno(int idalumno) {
        this.idalumno = idalumno;
    }

    public int getCarreraIdcarrera() {
        return carreraIdcarrera;
    }

    public void setCarreraIdcarrera(int carreraIdcarrera) {
        this.carreraIdcarrera = carreraIdcarrera;
    }

    public int getCarreraFacultadIdfacultad() {
        return carreraFacultadIdfacultad;
    }

    public void setCarreraFacultadIdfacultad(int carreraFacultadIdfacultad) {
        this.carreraFacultadIdfacultad = carreraFacultadIdfacultad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idalumno;
        hash += (int) carreraIdcarrera;
        hash += (int) carreraFacultadIdfacultad;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AlumnoPK)) {
            return false;
        }
        AlumnoPK other = (AlumnoPK) object;
        if (this.idalumno != other.idalumno) {
            return false;
        }
        if (this.carreraIdcarrera != other.carreraIdcarrera) {
            return false;
        }
        if (this.carreraFacultadIdfacultad != other.carreraFacultadIdfacultad) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.taw.appalumno.enditades.AlumnoPK[ idalumno=" + idalumno + ", carreraIdcarrera=" + carreraIdcarrera + ", carreraFacultadIdfacultad=" + carreraFacultadIdfacultad + " ]";
    }
    
}
