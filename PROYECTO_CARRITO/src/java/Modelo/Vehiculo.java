package Modelo;

public class Vehiculo {
    private int idVehiculo;
    private int idCliente;
    private String cliente;
    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private String placa;
    private int kilometraje;
    private String estado;

    public Vehiculo() {
    }

    public Vehiculo(int idVehiculo, int idCliente, String cliente, String marca, String modelo, int anio, String color, String placa, int kilometraje, String estado) {
        this.idVehiculo = idVehiculo;
        this.idCliente = idCliente;
        this.cliente = cliente;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.placa = placa;
        this.kilometraje = kilometraje;
        this.estado = estado;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getCliente() {
        return cliente;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public String getColor() {
        return color;
    }

    public String getPlaca() {
        return placa;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public String getEstado() {
        return estado;
    }

    public String getNombreVehiculo() {
        return marca + " " + modelo + " - " + placa;
    }
}