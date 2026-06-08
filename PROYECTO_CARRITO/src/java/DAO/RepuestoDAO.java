package DAO;

import Conexion.Conectar;
import Modelo.Repuesto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepuestoDAO extends Conectar {

    public boolean crear(Repuesto r) {
        conectar();
        String sql = "INSERT INTO repuestos (nombre,categoria,stock,stock_minimo,precio,estado) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setString(2, r.getCategoria());
            ps.setInt(3, r.getStock());
            ps.setInt(4, r.getStockMinimo());
            ps.setBigDecimal(5, r.getPrecio());
            ps.setString(6, r.getEstado());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public List<Repuesto> obtenerTodos() {
        conectar();
        List<Repuesto> lista = new ArrayList<>();
        String sql = "SELECT * FROM repuestos ORDER BY id_repuesto DESC";
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Repuesto(rs.getInt("id_repuesto"), rs.getString("nombre"), rs.getString("categoria"), rs.getInt("stock"), rs.getInt("stock_minimo"), rs.getBigDecimal("precio"), rs.getString("estado")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public boolean borrar(int idRepuesto) {
        conectar();
        String sql = "UPDATE repuestos SET estado='Inactivo' WHERE id_repuesto=?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setInt(1, idRepuesto);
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