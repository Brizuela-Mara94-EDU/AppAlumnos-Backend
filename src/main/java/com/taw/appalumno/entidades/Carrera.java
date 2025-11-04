/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taw.appalumno.entidades;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author brizu
 */
@Entity
@Table(name = "carrera")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Carrera.findAll", query = "SELECT c FROM Carrera c"),
    @NamedQuery(name = "Carrera.findByIdcarrera", query = "SELECT c FROM Carrera c WHERE c.carreraPK.idcarrera = :idcarrera"),
    @NamedQuery(name = "Carrera.findByNombreCar", query = "SELECT c FROM Carrera c WHERE c.nombreCar = :nombreCar"),
    @NamedQuery(name = "Carrera.findByFacultadIdfacultad", query = "SELECT c FROM Carrera c WHERE c.carreraPK.facultadIdfacultad = :facultadIdfacultad")})
public class Carrera implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected CarreraPK carreraPK;
    @Size(max = 45)
    @Column(name = "nombre_car")
    private String nombreCar;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "carrera", fetch = FetchType.EAGER)
    private Collection<Alumno> alumnoCollection;
    @JoinColumn(name = "facultad_idfacultad", referencedColumnName = "idfacultad", insertable = false, updatable = false)
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Facultad facultad;

    public Carrera() {
    }

    public Carrera(CarreraPK carreraPK) {
        this.carreraPK = carreraPK;
    }

    public Carrera(int idcarrera, int facultadIdfacultad) {
        this.carreraPK = new CarreraPK(idcarrera, facultadIdfacultad);
    }

    public CarreraPK getCarreraPK() {
        return carreraPK;
    }

    public void setCarreraPK(CarreraPK carreraPK) {
        this.carreraPK = carreraPK;
    }

    public String getNombreCar() {
        return nombreCar;
    }

    public void setNombreCar(String nombreCar) {
        this.nombreCar = nombreCar;
    }

    @XmlTransient
    public Collection<Alumno> getAlumnoCollection() {
        return alumnoCollection;
    }

    public void setAlumnoCollection(Collection<Alumno> alumnoCollection) {
        this.alumnoCollection = alumnoCollection;
    }

    public Facultad getFacultad() {
        return facultad;
    }

    public void setFacultad(Facultad facultad) {
        this.facultad = facultad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (carreraPK != null ? carreraPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Carrera)) {
            return false;
        }
        Carrera other = (Carrera) object;
        if ((this.carreraPK == null && other.carreraPK != null) || (this.carreraPK != null && !this.carreraPK.equals(other.carreraPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.taw.appalumno.enditades.Carrera[ carreraPK=" + carreraPK + " ]";
    }
    
}
