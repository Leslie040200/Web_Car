package Modelo;

import java.sql.Date;

public class Cliente {
    private int idCliente;
    private String nombreCompleto;
    private String dni;
    private String telefono;
    private String correo;
    private String direccion;
    private String estado;
    private Date fechaRegistro;

    public Cliente() {
    }

    public Cliente(int idCliente, String nombreCompleto, String dni, String telefono, String correo, String direccion, String estado, Date fechaRegistro) {
        this.idCliente = idCliente;
        this.nombreCompleto = nombreCompleto;
        this.dni = dni;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getEstado() {
        return estado;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }
}