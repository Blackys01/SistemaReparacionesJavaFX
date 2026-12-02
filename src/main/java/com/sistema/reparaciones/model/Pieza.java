package com.sistema.reparaciones.model;

public class Pieza {
    private int piezaId;
    private String nombre;
    private String descripcion;

    public Pieza(int piezaId, String nombre, String descripcion) {
        this.piezaId = piezaId;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getPiezaId() { return piezaId; }
    public void setPiezaId(int piezaId) { this.piezaId = piezaId; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return nombre;
    }
}
