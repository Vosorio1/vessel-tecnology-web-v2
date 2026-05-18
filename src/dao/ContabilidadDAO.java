package dao;

import model.Transaccion;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Contabilidad
 * Evidencia: AA5-EV03
 */
public class ContabilidadDAO {

    public List<Transaccion> listarTodos() {
        List<Transaccion> lista = new ArrayList<>();
        String sql = "SELECT * FROM contabilidad ORDER BY fecha_registro DESC";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) lista.add(mapearTransaccion(rs));
        } catch (SQLException e) {
            System.err.println("Error listando contabilidad: " + e.getMessage());
        }
        return lista;
    }

    public boolean insertar(Transaccion t) {
        String sql = "INSERT INTO contabilidad (tipo_transaccion, concepto, monto, categoria, fecha_transaccion, referencia, metodo_pago, responsable, observaciones) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, t.getTipoTransaccion());
            stmt.setString(2, t.getConcepto());
            stmt.setDouble(3, t.getMonto());
            stmt.setString(4, t.getCategoria());
            stmt.setString(5, t.getFechaTransaccion());
            stmt.setString(6, t.getReferencia());
            stmt.setString(7, t.getMetodoPago());
            stmt.setString(8, t.getResponsable());
            stmt.setString(9, t.getObservaciones());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error insertando transaccion: " + e.getMessage());
            return false;
        }
    }

    public double sumarIngresos() {
        String sql = "SELECT COALESCE(SUM(monto), 0) FROM contabilidad WHERE tipo_transaccion = 'ingreso' AND estado = 'completado'";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            System.err.println("Error sumando ingresos: " + e.getMessage());
        }
        return 0;
    }

    public double sumarEgresos() {
        String sql = "SELECT COALESCE(SUM(monto), 0) FROM contabilidad WHERE tipo_transaccion = 'egreso' AND estado = 'completado'";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            System.err.println("Error sumando egresos: " + e.getMessage());
        }
        return 0;
    }

    private Transaccion mapearTransaccion(ResultSet rs) throws SQLException {
        Transaccion t = new Transaccion();
        t.setId(rs.getInt("id"));
        t.setTipoTransaccion(rs.getString("tipo_transaccion"));
        t.setConcepto(rs.getString("concepto"));
        t.setMonto(rs.getDouble("monto"));
        t.setCategoria(rs.getString("categoria"));
        t.setFechaTransaccion(rs.getDate("fecha_transaccion").toString());
        t.setReferencia(rs.getString("referencia"));
        t.setMetodoPago(rs.getString("metodo_pago"));
        t.setEstado(rs.getString("estado"));
        t.setResponsable(rs.getString("responsable"));
        t.setObservaciones(rs.getString("observaciones"));
        t.setFechaRegistro(rs.getTimestamp("fecha_registro").toString());
        return t;
    }
}
