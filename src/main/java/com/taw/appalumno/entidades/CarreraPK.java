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
public class CarreraPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "idcarrera")
    private int idcarrera;
    @Basic(optional = false)
    @NotNull
    @Column(name = "facultad_idfacultad")
    private int facultadIdfacultad;

    public CarreraPK() {
    }

    public CarreraPK(int idcarrera, int facultadIdfacultad) {
        this.idcarrera = idcarrera;
        this.facultadIdfacultad = facultadIdfacultad;
    }

    public int getIdcarrera() {
        return idcarrera;
    }

    public void setIdcarrera(int idcarrera) {
        this.idcarrera = idcarrera;
    }

    public int getFacultadIdfacultad() {
        return facultadIdfacultad;
    }

    public void setFacultadIdfacultad(int facultadIdfacultad) {
        this.facultadIdfacultad = facultadIdfacultad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idcarrera;
        hash += (int) facultadIdfacultad;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CarreraPK)) {
            return false;
        }
        CarreraPK other = (CarreraPK) object;
        if (this.idcarrera != other.idcarrera) {
            return false;
        }
        if (this.facultadIdfacultad != other.facultadIdfacultad) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.taw.appalumno.enditades.CarreraPK[ idcarrera=" + idcarrera + ", facultadIdfacultad=" + facultadIdfacultad + " ]";
    }
    
}
