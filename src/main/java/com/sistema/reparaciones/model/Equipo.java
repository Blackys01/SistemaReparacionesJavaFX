package com.sistema.reparaciones.model;
public class Equipo {
    private int equipoId;
    private int clienteId;
    private String nombreCliente;
    private String tipoEquipo;
    private String marca;
    private String modelo;
    private String descripcion;
    public Equipo(int equipoId, int clienteId, String tipoEquipo, String marca, String modelo, String descripcion) {
        this.equipoId = equipoId;
        this.clienteId = clienteId;
        this.tipoEquipo = tipoEquipo;
        this.marca = marca;
        this.modelo = modelo;
        this.descripcion = descripcion;
    }
    public int getEquipoId() {
        return equipoId;
    }
    public void setEquipoId(int equipoId) {
        this.equipoId = equipoId;
    }
    public int getClienteId() {
        return clienteId;
    }
    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }
    public String getNombreCliente() {
        return nombreCliente;
    }
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    public String getTipoEquipo() {
        return tipoEquipo;
    }
    public void setTipoEquipo(String tipoEquipo) {
        this.tipoEquipo = tipoEquipo;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}