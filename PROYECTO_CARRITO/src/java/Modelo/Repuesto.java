package Modelo;

import java.math.BigDecimal;

public class Repuesto {
    private int idRepuesto;
    private String nombre;
    private String categoria;
    private int stock;
    private int stockMinimo;
    private BigDecimal precio;
    private String estado;

    public Repuesto() {
    }

    public Repuesto(int idRepuesto, String nombre, String categoria, int stock, int stockMinimo, BigDecimal precio, String estado) {
        this.idRepuesto = idRepuesto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.precio = precio;
        this.estado = estado;
    }

    public int getIdRepuesto() {
        return idRepuesto;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getStock() {
        return stock;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public String getEstado() {
        return estado;
    }
}