package Modelo;

import java.math.BigDecimal;
import java.sql.Date;

public class OrdenTrabajo {
    private int idOrden;
    private String codigo;
    private int idCliente;
    private int idVehiculo;
    private int idServicio;
    private int idMecanico;
    private String cliente;
    private String vehiculo;
    private String servicio;
    private String mecanico;
    private Date fechaIngreso;
    private Date fechaEntrega;
    private String estado;
    private BigDecimal total;
    private String observacion;

    public OrdenTrabajo() {
    }

    public OrdenTrabajo(int idOrden, String codigo, int idCliente, int idVehiculo, int idServicio, int idMecanico, String cliente, String vehiculo, String servicio, String mecanico, Date fechaIngreso, Date fechaEntrega, String estado, BigDecimal total, String observacion) {
        this.idOrden = idOrden;
        this.codigo = codigo;
        this.idCliente = idCliente;
        this.idVehiculo = idVehiculo;
        this.idServicio = idServicio;
        this.idMecanico = idMecanico;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.servicio = servicio;
        this.mecanico = mecanico;
        this.fechaIngreso = fechaIngreso;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
        this.total = total;
        this.observacion = observacion;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public int getIdMecanico() {
        return idMecanico;
    }

    public String getCliente() {
        return cliente;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public String getServicio() {
        return servicio;
    }

    public String getMecanico() {
        return mecanico;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getObservacion() {
        return observacion;
    }
}