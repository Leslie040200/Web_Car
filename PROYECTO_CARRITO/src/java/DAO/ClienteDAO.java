package DAO;

import Conexion.Conectar;
import Modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO extends Conectar {

    public boolean crear(Cliente c) {
        conectar();
        String sql = "INSERT INTO clientes (nombre_completo,dni,telefono,correo,direccion,estado,fecha_registro) VALUES (?,?,?,?,?,?,CURDATE())";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, c.getNombreCompleto());
            ps.setString(2, c.getDni());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            ps.setString(5, c.getDireccion());
            ps.setString(6, c.getEstado());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public List<Cliente> obtenerTodos() {
        conectar();
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY id_cliente DESC";
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cliente(rs.getInt("id_cliente"), rs.getString("nombre_completo"), rs.getString("dni"), rs.getString("telefono"), rs.getString("correo"), rs.getString("direccion"), rs.getString("estado"), rs.getDate("fecha_registro")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public List<Cliente> buscar(String dato) {
        conectar();
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE nombre_completo LIKE ? OR dni LIKE ? OR correo LIKE ? ORDER BY id_cliente DESC";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            String valor = "%" + dato + "%";
            ps.setString(1, valor);
            ps.setString(2, valor);
            ps.setString(3, valor);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Cliente(rs.getInt("id_cliente"), rs.getString("nombre_completo"), rs.getString("dni"), rs.getString("telefono"), rs.getString("correo"), rs.getString("direccion"), rs.getString("estado"), rs.getDate("fecha_registro")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public boolean borrar(int idCliente) {
        conectar();
        String sql = "UPDATE clientes SET estado='Inactivo' WHERE id_cliente=?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setInt(1, idCliente);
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