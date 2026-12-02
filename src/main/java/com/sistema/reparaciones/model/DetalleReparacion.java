package com.sistema.reparaciones.model;

import java.math.BigDecimal;

public class DetalleReparacion {
    private int detalleId;
    private int reparacionId;
    private int piezaId;
    private String nombrePieza;
    private int cantidad;
    private String motivoCambio;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;

    public DetalleReparacion(int detalleId, int reparacionId, int piezaId, String nombrePieza,
                             int cantidad, String motivoCambio, BigDecimal precioUnitario, BigDecimal subtotal) {
        this.detalleId = detalleId;
        this.reparacionId = reparacionId;
        this.piezaId = piezaId;
        this.nombrePieza = nombrePieza;
        this.cantidad = cantidad;
        this.motivoCambio = motivoCambio;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    public int getDetalleId() { return detalleId; }
    public int getReparacionId() { return reparacionId; }
    public int getPiezaId() { return piezaId; }
    public String getNombrePieza() { return nombrePieza; }
    public int getCantidad() { return cantidad; }
    public String getMotivoCambio() { return motivoCambio; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public BigDecimal getSubtotal() { return subtotal; }
}
