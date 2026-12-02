package com.sistema.reparaciones.dao;

import java.sql.SQLException;

/**
 * Error de acceso a datos con un mensaje claro para mostrar al usuario.
 * Los DAO la lanzan (despues de hacer rollback) en lugar de ocultar el error.
 */
public class DAOException extends RuntimeException {

    public DAOException(String mensaje) {
        super(mensaje);
    }

    public DAOException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    /** Traduce un SQLException a un mensaje entendible segun su SQLState. */
    public static DAOException de(SQLException e) {
        String estado = e.getSQLState() == null ? "" : e.getSQLState();
        String mensaje;
        switch (estado) {
            case "23505":
                mensaje = "Ya existe un registro con ese valor (dato duplicado, por ejemplo el correo).";
                break;
            case "23503":
                mensaje = "La operación no se puede realizar porque el registro está relacionado con otros datos.";
                break;
            case "23514":
                mensaje = "Alguno de los valores no cumple las restricciones de la base de datos (por ejemplo estado, cantidad o costos).";
                break;
            case "23502":
                mensaje = "Falta un dato obligatorio.";
                break;
            default:
                mensaje = "Error de base de datos: " + e.getMessage();
        }
        return new DAOException(mensaje, e);
    }
}
