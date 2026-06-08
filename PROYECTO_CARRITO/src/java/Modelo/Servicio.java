package Modelo;

import java.math.BigDecimal;

public class Servicio {
    private int idServicio;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private String estado;
    private int totalOrdenes;

    public Servicio() {
    }

    public Servicio(int idServicio, String nombre, String descripcion, BigDecimal precio, String estado, int totalOrdenes) {
        this.idServicio = idServicio;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.estado = estado;
        this.totalOrdenes = totalOrdenes;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public String getEstado() {
        return estado;
    }

    public int getTotalOrdenes() {
        return totalOrdenes;
    }
}