package com.sistema.reparaciones.model;


public class Cliente {
    private int clienteid;
    private String nombre;
    private String telefono;
    private String correo;

    public int getClienteId() {
        return clienteid;
    }

    public void setClienteId(int clienteid) {
        this.clienteid = clienteid;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Cliente(int clienteid, String nombre, String telefono, String correo) {
        this.clienteid = clienteid;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }
}

