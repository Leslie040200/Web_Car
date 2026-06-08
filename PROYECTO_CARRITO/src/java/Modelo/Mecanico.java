package Modelo;

public class Mecanico {
    private int idMecanico;
    private String nombre;
    private String especialidad;
    private String telefono;
    private String estado;

    public Mecanico() {
    }

    public Mecanico(int idMecanico, String nombre, String especialidad, String telefono, String estado) {
        this.idMecanico = idMecanico;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.estado = estado;
    }

    public int getIdMecanico() {
        return idMecanico;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEstado() {
        return estado;
    }
}