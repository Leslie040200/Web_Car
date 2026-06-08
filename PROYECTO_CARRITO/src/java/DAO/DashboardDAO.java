package DAO;

import Conexion.Conectar;
import Modelo.Dashboard;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DashboardDAO extends Conectar {

    public Dashboard obtenerResumen() {
        Dashboard d = new Dashboard();
        d.setVehiculosAtendidos(contar("SELECT COUNT(DISTINCT id_vehiculo) FROM ordenes"));
        d.setServiciosRealizados(contar("SELECT COUNT(*) FROM ordenes"));
        d.setCitasPendientes(contar("SELECT COUNT(*) FROM citas WHERE estado='Pendiente'"));
        d.setStockRepuestos(contar("SELECT IFNULL(SUM(stock),0) FROM repuestos WHERE estado='Activo'"));
        d.setIngresosMensuales(monto("SELECT IFNULL(SUM(total),0) FROM ordenes WHERE MONTH(fecha_ingreso)=MONTH(CURDATE()) AND YEAR(fecha_ingreso)=YEAR(CURDATE())"));
        return d;
    }

    private int contar(String sql) {
        conectar();
        int total = 0;
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return total;
    }

    private BigDecimal monto(String sql) {
        conectar();
        BigDecimal total = BigDecimal.ZERO;
        try (Statement st = getConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                total = rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            desconectar();
        }
        return total;
    }
}