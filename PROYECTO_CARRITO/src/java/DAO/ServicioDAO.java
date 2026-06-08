package DAO;

import Conexion.Conectar;
import Modelo.Servicio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAO extends Conectar {

    public boolean crear(Servicio s) {
        conectar();
        String sql = "INSERT INTO servicios (nombre,descripcion,precio,estado) VALUES (?,?,?,?)";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDescripcion());
            ps.setBigDecimal(3, s.getPrecio());
            ps.setString(4, s.getEstado());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public List<Servicio> obtenerTodos() {
        conectar();
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT s.*, COUNT(o.id_orden) AS total_ordenes FROM servicios s LEFT JOIN ordenes o ON s.id_servicio=o.id_servicio GROUP BY s.id_servicio ORDER BY s.id_servicio ASC";
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Servicio(rs.getInt("id_servicio"), rs.getString("nombre"), rs.getString("descripcion"), rs.getBigDecimal("precio"), rs.getString("estado"), rs.getInt("total_ordenes")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public boolean borrar(int idServicio) {
        conectar();
        String sql = "UPDATE servicios SET estado='Inactivo' WHERE id_servicio=?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setInt(1, idServicio);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }
}