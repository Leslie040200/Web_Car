package DAO;

import Conexion.Conectar;
import Modelo.Vehiculo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO extends Conectar {

    public boolean crear(Vehiculo v) {
        conectar();
        String sql = "INSERT INTO vehiculos (id_cliente,marca,modelo,anio,color,placa,kilometraje,estado) VALUES (?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setInt(1, v.getIdCliente());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setInt(4, v.getAnio());
            ps.setString(5, v.getColor());
            ps.setString(6, v.getPlaca());
            ps.setInt(7, v.getKilometraje());
            ps.setString(8, v.getEstado());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public List<Vehiculo> obtenerTodos() {
        conectar();
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT v.*, c.nombre_completo FROM vehiculos v INNER JOIN clientes c ON v.id_cliente=c.id_cliente ORDER BY v.id_vehiculo DESC";
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Vehiculo(rs.getInt("id_vehiculo"), rs.getInt("id_cliente"), rs.getString("nombre_completo"), rs.getString("marca"), rs.getString("modelo"), rs.getInt("anio"), rs.getString("color"), rs.getString("placa"), rs.getInt("kilometraje"), rs.getString("estado")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public List<Vehiculo> buscar(String dato) {
        conectar();
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT v.*, c.nombre_completo FROM vehiculos v INNER JOIN clientes c ON v.id_cliente=c.id_cliente WHERE v.marca LIKE ? OR v.modelo LIKE ? OR v.placa LIKE ? OR c.nombre_completo LIKE ? ORDER BY v.id_vehiculo DESC";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            String valor = "%" + dato + "%";
            ps.setString(1, valor);
            ps.setString(2, valor);
            ps.setString(3, valor);
            ps.setString(4, valor);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Vehiculo(rs.getInt("id_vehiculo"), rs.getInt("id_cliente"), rs.getString("nombre_completo"), rs.getString("marca"), rs.getString("modelo"), rs.getInt("anio"), rs.getString("color"), rs.getString("placa"), rs.getInt("kilometraje"), rs.getString("estado")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public boolean borrar(int idVehiculo) {
        conectar();
        String sql = "UPDATE vehiculos SET estado='Inactivo' WHERE id_vehiculo=?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setInt(1, idVehiculo);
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