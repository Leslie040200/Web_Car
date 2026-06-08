package Modelo;

import java.math.BigDecimal;

public class Dashboard {
    private int vehiculosAtendidos;
    private int serviciosRealizados;
    private int citasPendientes;
    private int stockRepuestos;
    private BigDecimal ingresosMensuales;

    public Dashboard() {
    }

    public int getVehiculosAtendidos() {
        return vehiculosAtendidos;
    }

    public void setVehiculosAtendidos(int vehiculosAtendidos) {
        this.vehiculosAtendidos = vehiculosAtendidos;
    }

    public int getServiciosRealizados() {
        return serviciosRealizados;
    }

    public void setServiciosRealizados(int serviciosRealizados) {
        this.serviciosRealizados = serviciosRealizados;
    }

    public int getCitasPendientes() {
        return citasPendientes;
    }

    public void setCitasPendientes(int citasPendientes) {
        this.citasPendientes = citasPendientes;
    }

    public int getStockRepuestos() {
        return stockRepuestos;
    }

    public void setStockRepuestos(int stockRepuestos) {
        this.stockRepuestos = stockRepuestos;
    }

    public BigDecimal getIngresosMensuales() {
        return ingresosMensuales;
    }

    public void setIngresosMensuales(BigDecimal ingresosMensuales) {
        this.ingresosMensuales = ingresosMensuales;
    }
}