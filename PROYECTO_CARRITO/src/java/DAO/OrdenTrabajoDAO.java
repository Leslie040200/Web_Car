package DAO;

import Conexion.Conectar;
import Modelo.OrdenTrabajo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdenTrabajoDAO extends Conectar {

    public boolean crear(OrdenTrabajo o) {
        conectar();
        String sql = "INSERT INTO ordenes (codigo,id_cliente,id_vehiculo,id_servicio,id_mecanico,fecha_ingreso,fecha_entrega,estado,total,observacion) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, o.getCodigo());
            ps.setInt(2, o.getIdCliente());
            ps.setInt(3, o.getIdVehiculo());
            ps.setInt(4, o.getIdServicio());
            ps.setInt(5, o.getIdMecanico());
            ps.setDate(6, o.getFechaIngreso());
            ps.setDate(7, o.getFechaEntrega());
            ps.setString(8, o.getEstado());
            ps.setBigDecimal(9, o.getTotal());
            ps.setString(10, o.getObservacion());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public List<OrdenTrabajo> obtenerTodos() {
        conectar();
        List<OrdenTrabajo> lista = new ArrayList<>();
        String sql = "SELECT o.*, c.nombre_completo, CONCAT(v.marca,' ',v.modelo,' ',v.anio) AS vehiculo, s.nombre AS servicio, m.nombre AS mecanico FROM ordenes o INNER JOIN clientes c ON o.id_cliente=c.id_cliente INNER JOIN vehiculos v ON o.id_vehiculo=v.id_vehiculo INNER JOIN servicios s ON o.id_servicio=s.id_servicio INNER JOIN mecanicos m ON o.id_mecanico=m.id_mecanico ORDER BY o.id_orden DESC";
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new OrdenTrabajo(rs.getInt("id_orden"), rs.getString("codigo"), rs.getInt("id_cliente"), rs.getInt("id_vehiculo"), rs.getInt("id_servicio"), rs.getInt("id_mecanico"), rs.getString("nombre_completo"), rs.getString("vehiculo"), rs.getString("servicio"), rs.getString("mecanico"), rs.getDate("fecha_ingreso"), rs.getDate("fecha_entrega"), rs.getString("estado"), rs.getBigDecimal("total"), rs.getString("observacion")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public List<OrdenTrabajo> obtenerUltimas(int limite) {
        conectar();
        List<OrdenTrabajo> lista = new ArrayList<>();
        String sql = "SELECT o.*, c.nombre_completo, CONCAT(v.marca,' ',v.modelo,' ',v.anio) AS vehiculo, s.nombre AS servicio, m.nombre AS mecanico FROM ordenes o INNER JOIN clientes c ON o.id_cliente=c.id_cliente INNER JOIN vehiculos v ON o.id_vehiculo=v.id_vehiculo INNER JOIN servicios s ON o.id_servicio=s.id_servicio INNER JOIN mecanicos m ON o.id_mecanico=m.id_mecanico ORDER BY o.id_orden DESC LIMIT ?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setInt(1, limite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new OrdenTrabajo(rs.getInt("id_orden"), rs.getString("codigo"), rs.getInt("id_cliente"), rs.getInt("id_vehiculo"), rs.getInt("id_servicio"), rs.getInt("id_mecanico"), rs.getString("nombre_completo"), rs.getString("vehiculo"), rs.getString("servicio"), rs.getString("mecanico"), rs.getDate("fecha_ingreso"), rs.getDate("fecha_entrega"), rs.getString("estado"), rs.getBigDecimal("total"), rs.getString("observacion")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }
}