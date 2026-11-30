package com.sistema.reparaciones.model;

import java.time.LocalDate;
import java.math.BigDecimal;

public class Reparaciones {
    private int reparacionId;
    private int equipoId;
    private int tecnicoId;
    private LocalDate fechaIngreso;
    private LocalDate fechaInicio;
    private LocalDate fechaFinalizacion;
    private int tiempoEstimado;
    private String estado;
    private String tipoReparacion;
    private String problemaReportado;
    private String estadoFisicoIngreso;
    private BigDecimal costoManoObra;
    private BigDecimal costoTotal;

    public Reparaciones(int reparacionId, int equipoId, int tecnicoId, LocalDate fechaIngreso, LocalDate fechaInicio, LocalDate fechaFinalizacion, int tiempoEstimado, String estado, String tipoReparacion, String problemaReportado, String estadoFisicoIngreso, BigDecimal costoManoObra, BigDecimal costoTotal) {
        this.reparacionId = reparacionId;
        this.equipoId = equipoId;
        this.tecnicoId = tecnicoId;
        this.fechaIngreso = fechaIngreso;
        this.fechaInicio = fechaInicio;
        this.fechaFinalizacion = fechaFinalizacion;
        this.tiempoEstimado = tiempoEstimado;
        this.estado = estado;
        this.tipoReparacion = tipoReparacion;
        this.problemaReportado = problemaReportado;
        this.estadoFisicoIngreso = estadoFisicoIngreso;
        this.costoManoObra = costoManoObra;
        this.costoTotal = costoTotal;
    }

    public int getReparacionId() {
        return reparacionId;
    }

    public void setReparacionId(int reparacionId) {
        this.reparacionId = reparacionId;
    }

    public int getEquipoId() {
        return equipoId;
    }

    public void setEquipoId(int equipoId) {
        this.equipoId = equipoId;
    }

    public int getTecnicoId() {
        return tecnicoId;
    }

    public void setTecnicoId(int tecnicoId) {
        this.tecnicoId = tecnicoId;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(LocalDate fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public int getTiempoEstimado() {
        return tiempoEstimado;
    }

    public void setTiempoEstimado(int tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipoReparacion() {
        return tipoReparacion;
    }

    public void setTipoReparacion(String tipoReparacion) {
        this.tipoReparacion = tipoReparacion;
    }

    public String getProblemaReportado() {
        return problemaReportado;
    }

    public void setProblemaReportado(String problemaReportado) {
        this.problemaReportado = problemaReportado;
    }

    public String getEstadoFisicoIngreso() {
        return estadoFisicoIngreso;
    }

    public void setEstadoFisicoIngreso(String estadoFisicoIngreso) {
        this.estadoFisicoIngreso = estadoFisicoIngreso;
    }

    public BigDecimal getCostoManoObra() {
        return costoManoObra;
    }

    public void setCostoManoObra(BigDecimal costoManoObra) {
        this.costoManoObra = costoManoObra;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }
}