package Modelo;

public class UsuarioSistema {
    private int idUsuario;
    private String nombre;
    private String correo;
    private String usuario;
    private String clave;
    private int idRol;
    private String rol;
    private String estado;

    public UsuarioSistema() {
    }

    public UsuarioSistema(int idUsuario, String nombre, String correo, String usuario, String clave, int idRol, String rol, String estado) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.usuario = usuario;
        this.clave = clave;
        this.idRol = idRol;
        this.rol = rol;
        this.estado = estado;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getClave() {
        return clave;
    }

    public int getIdRol() {
        return idRol;
    }

    public String getRol() {
        return rol;
    }

    public String getEstado() {
        return estado;
    }
}