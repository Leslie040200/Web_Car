package DAO;

import Conexion.Conectar;
import Modelo.Cita;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO extends Conectar {

    public boolean crear(Cita c) {
        conectar();
        String sql = "INSERT INTO citas (id_cliente,id_vehiculo,id_servicio,fecha,hora,estado,observacion) VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setInt(1, c.getIdCliente());
            ps.setInt(2, c.getIdVehiculo());
            ps.setInt(3, c.getIdServicio());
            ps.setDate(4, c.getFecha());
            ps.setTime(5, c.getHora());
            ps.setString(6, c.getEstado());
            ps.setString(7, c.getObservacion());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public List<Cita> obtenerTodos() {
        conectar();
        List<Cita> lista = new ArrayList<>();
        String sql = "SELECT ci.*, c.nombre_completo, CONCAT(v.marca,' ',v.modelo,' - ',v.placa) AS vehiculo, s.nombre AS servicio FROM citas ci INNER JOIN clientes c ON ci.id_cliente=c.id_cliente INNER JOIN vehiculos v ON ci.id_vehiculo=v.id_vehiculo INNER JOIN servicios s ON ci.id_servicio=s.id_servicio ORDER BY ci.fecha DESC, ci.hora DESC";
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cita(rs.getInt("id_cita"), rs.getInt("id_cliente"), rs.getInt("id_vehiculo"), rs.getInt("id_servicio"), rs.getString("nombre_completo"), rs.getString("vehiculo"), rs.getString("servicio"), rs.getDate("fecha"), rs.getTime("hora"), rs.getString("estado"), rs.getString("observacion")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public boolean cambiarEstado(int idCita, String estado) {
        conectar();
        String sql = "UPDATE citas SET estado=? WHERE id_cita=?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, idCita);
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