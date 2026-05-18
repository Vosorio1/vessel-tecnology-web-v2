package dao;

import model.Operacion;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Operaciones
 * Evidencia: AA5-EV03
 */
public class OperacionesDAO {

    public List<Operacion> listarTodos() {
        List<Operacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM operaciones ORDER BY fecha_registro DESC";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) lista.add(mapearOperacion(rs));
        } catch (SQLException e) {
            System.err.println("Error listando operaciones: " + e.getMessage());
        }
        return lista;
    }

    public boolean insertar(Operacion o) {
        String sql = "INSERT INTO operaciones (codigo_operacion, tipo_operacion, nombre_embarcacion, cliente, descripcion, fecha_inicio, fecha_fin_estimada, estado, prioridad, responsable, costo_estimado, ubicacion) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, o.getCodigoOperacion());
            stmt.setString(2, o.getTipoOperacion());
            stmt.setString(3, o.getNombreEmbarcacion());
            stmt.setString(4, o.getCliente());
            stmt.setString(5, o.getDescripcion());
            stmt.setString(6, o.getFechaInicio());
            stmt.setString(7, o.getFechaFinEstimada());
            stmt.setString(8, o.getEstado());
            stmt.setString(9, o.getPrioridad());
            stmt.setString(10, o.getResponsable());
            stmt.setDouble(11, o.getCostoEstimado());
            stmt.setString(12, o.getUbicacion());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error insertando operacion: " + e.getMessage());
            return false;
        }
    }

    public int contarActivas() {
        String sql = "SELECT COUNT(*) FROM operaciones WHERE estado = 'en_proceso'";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error contando operaciones activas: " + e.getMessage());
        }
        return 0;
    }

    public int contarCompletadas() {
        String sql = "SELECT COUNT(*) FROM operaciones WHERE estado = 'completada'";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error contando operaciones completadas: " + e.getMessage());
        }
        return 0;
    }

    private Operacion mapearOperacion(ResultSet rs) throws SQLException {
        Operacion o = new Operacion();
        o.setId(rs.getInt("id"));
        o.setCodigoOperacion(rs.getString("codigo_operacion"));
        o.setTipoOperacion(rs.getString("tipo_operacion"));
        o.setNombreEmbarcacion(rs.getString("nombre_embarcacion"));
        o.setCliente(rs.getString("cliente"));
        o.setDescripcion(rs.getString("descripcion"));
        o.setFechaInicio(rs.getDate("fecha_inicio").toString());
        o.setFechaFinEstimada(rs.getDate("fecha_fin_estimada") != null ? rs.getDate("fecha_fin_estimada").toString() : null);
        o.setFechaFinReal(rs.getDate("fecha_fin_real") != null ? rs.getDate("fecha_fin_real").toString() : null);
        o.setEstado(rs.getString("estado"));
        o.setPrioridad(rs.getString("prioridad"));
        o.setResponsable(rs.getString("responsable"));
        o.setCostoEstimado(rs.getDouble("costo_estimado"));
        o.setCostoReal(rs.getDouble("costo_real"));
        o.setUbicacion(rs.getString("ubicacion"));
        o.setFechaRegistro(rs.getTimestamp("fecha_registro").toString());
        return o;
    }
}
