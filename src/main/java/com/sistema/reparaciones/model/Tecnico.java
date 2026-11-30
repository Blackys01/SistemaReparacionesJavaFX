package com.sistema.reparaciones.model;
public class Tecnico {
    private int tecnicoId;
    private String nombre;
    private String especialidad;
    private String telefono;
    public Tecnico(int tecnicoId, String nombre, String especialidad, String telefono) {
        this.tecnicoId = tecnicoId;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
    }
    public int getTecnicoId() {
        return tecnicoId;
    }
    public void setTecnicoId(int tecnicoId) {
        this.tecnicoId = tecnicoId;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}