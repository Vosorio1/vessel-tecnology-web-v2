package dao;

import model.Producto;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Inventario
 * Evidencia: AA5-EV03
 */
public class InventarioDAO {

    public List<Producto> listarTodos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM inventario ORDER BY fecha_actualizacion DESC";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) productos.add(mapearProducto(rs));
        } catch (SQLException e) {
            System.err.println("Error listando inventario: " + e.getMessage());
        }
        return productos;
    }

    public Producto buscarPorId(int id) {
        String sql = "SELECT * FROM inventario WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapearProducto(rs);
        } catch (SQLException e) {
            System.err.println("Error buscando producto: " + e.getMessage());
        }
        return null;
    }

    public boolean insertar(Producto p) {
        String sql = "INSERT INTO inventario (codigo_producto, nombre, descripcion, categoria, cantidad_stock, cantidad_minima, precio_unitario, ubicacion_almacen, proveedor, fecha_ingreso) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getCodigoProducto());
            stmt.setString(2, p.getNombre());
            stmt.setString(3, p.getDescripcion());
            stmt.setString(4, p.getCategoria());
            stmt.setInt(5, p.getCantidadStock());
            stmt.setInt(6, p.getCantidadMinima());
            stmt.setDouble(7, p.getPrecioUnitario());
            stmt.setString(8, p.getUbicacionAlmacen());
            stmt.setString(9, p.getProveedor());
            stmt.setString(10, p.getFechaIngreso());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error insertando producto: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Producto p) {
        String sql = "UPDATE inventario SET nombre=?, descripcion=?, categoria=?, cantidad_stock=?, cantidad_minima=?, precio_unitario=?, ubicacion_almacen=?, proveedor=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getDescripcion());
            stmt.setString(3, p.getCategoria());
            stmt.setInt(4, p.getCantidadStock());
            stmt.setInt(5, p.getCantidadMinima());
            stmt.setDouble(6, p.getPrecioUnitario());
            stmt.setString(7, p.getUbicacionAlmacen());
            stmt.setString(8, p.getProveedor());
            stmt.setInt(9, p.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error actualizando producto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM inventario WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error eliminando producto: " + e.getMessage());
            return false;
        }
    }

    public int contarProductos() {
        String sql = "SELECT COUNT(*) FROM inventario WHERE estado != 'agotado'";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error contando productos: " + e.getMessage());
        }
        return 0;
    }

    public int contarBajoStock() {
        String sql = "SELECT COUNT(*) FROM inventario WHERE cantidad_stock <= cantidad_minima";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error contando bajo stock: " + e.getMessage());
        }
        return 0;
    }

    private Producto mapearProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getInt("id"));
        p.setCodigoProducto(rs.getString("codigo_producto"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setCategoria(rs.getString("categoria"));
        p.setCantidadStock(rs.getInt("cantidad_stock"));
        p.setCantidadMinima(rs.getInt("cantidad_minima"));
        p.setPrecioUnitario(rs.getDouble("precio_unitario"));
        p.setUbicacionAlmacen(rs.getString("ubicacion_almacen"));
        p.setProveedor(rs.getString("proveedor"));
        p.setEstado(rs.getString("estado"));
        p.setFechaIngreso(rs.getDate("fecha_ingreso").toString());
        p.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion").toString());
        return p;
    }
}
