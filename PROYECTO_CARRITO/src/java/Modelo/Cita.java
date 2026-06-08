package Modelo;

import java.sql.Date;
import java.sql.Time;

public class Cita {
    private int idCita;
    private int idCliente;
    private int idVehiculo;
    private int idServicio;
    private String cliente;
    private String vehiculo;
    private String servicio;
    private Date fecha;
    private Time hora;
    private String estado;
    private String observacion;

    public Cita() {
    }

    public Cita(int idCita, int idCliente, int idVehiculo, int idServicio, String cliente, String vehiculo, String servicio, Date fecha, Time hora, String estado, String observacion) {
        this.idCita = idCita;
        this.idCliente = idCliente;
        this.idVehiculo = idVehiculo;
        this.idServicio = idServicio;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.servicio = servicio;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getIdCita() {
        return idCita;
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

    public String getCliente() {
        return cliente;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public String getServicio() {
        return servicio;
    }

    public Date getFecha() {
        return fecha;
    }

    public Time getHora() {
        return hora;
    }

    public String getEstado() {
        return estado;
    }

    public String getObservacion() {
        return observacion;
    }
}