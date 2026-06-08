package DAO;

import Conexion.Conectar;
import Modelo.Mecanico;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MecanicoDAO extends Conectar {

    public List<Mecanico> obtenerTodos() {
        conectar();
        List<Mecanico> lista = new ArrayList<>();
        String sql = "SELECT * FROM mecanicos WHERE estado='Activo' ORDER BY nombre";
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Mecanico(rs.getInt("id_mecanico"), rs.getString("nombre"), rs.getString("especialidad"), rs.getString("telefono"), rs.getString("estado")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }
}