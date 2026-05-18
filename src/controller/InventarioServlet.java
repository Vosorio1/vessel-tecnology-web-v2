package controller;

import com.google.gson.Gson;
import dao.InventarioDAO;
import model.Producto;
import util.JsonResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

/**
 * API REST: Inventario
 * CRUD completo para gestion de productos
 * Vessel Tecnology SAS
 * Evidencia: AA5-EV03
 * 
 * ENDPOINTS:
 * GET    /api/inventario         - Listar todos
 * GET    /api/inventario/{id}    - Buscar por ID
 * POST   /api/inventario         - Crear producto
 * PUT    /api/inventario/{id}    - Actualizar producto
 * DELETE /api/inventario/{id}    - Eliminar producto
 */
@WebServlet(name = "InventarioServlet", urlPatterns = {"/api/inventario/*"})
public class InventarioServlet extends HttpServlet {

    private InventarioDAO inventarioDAO;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        inventarioDAO = new InventarioDAO();
        gson = new Gson();
        System.out.println("InventarioServlet inicializado");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");
        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            List<Producto> productos = inventarioDAO.listarTodos();
            JsonResponse.enviarExito(response, "Lista de inventario obtenida", productos);
        } else {
            try {
                int id = Integer.parseInt(pathInfo.substring(1));
                Producto p = inventarioDAO.buscarPorId(id);
                if (p != null) {
                    JsonResponse.enviarExito(response, "Producto encontrado", p);
                } else {
                    JsonResponse.enviarError(response, "Producto no encontrado", 404);
                }
            } catch (NumberFormatException e) {
                JsonResponse.enviarError(response, "ID invalido", 400);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) sb.append(line);

        Producto producto = gson.fromJson(sb.toString(), Producto.class);

        if (producto == null || producto.getCodigoProducto() == null) {
            JsonResponse.enviarError(response, "Datos de producto invalidos", 400);
            return;
        }

        if (inventarioDAO.insertar(producto)) {
            JsonResponse.enviarExito(response, "Producto creado correctamente", producto);
        } else {
            JsonResponse.enviarError(response, "Error al crear producto", 500);
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");
        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            JsonResponse.enviarError(response, "Se requiere ID para actualizar", 400);
            return;
        }

        try {
            int id = Integer.parseInt(pathInfo.substring(1));
            StringBuilder sb = new StringBuilder();
            BufferedReader reader = request.getReader();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line);

            Producto producto = gson.fromJson(sb.toString(), Producto.class);
            producto.setId(id);

            if (inventarioDAO.actualizar(producto)) {
                JsonResponse.enviarExito(response, "Producto actualizado", producto);
            } else {
                JsonResponse.enviarError(response, "No se pudo actualizar", 500);
            }
        } catch (NumberFormatException e) {
            JsonResponse.enviarError(response, "ID invalido", 400);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");
        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            JsonResponse.enviarError(response, "Se requiere ID para eliminar", 400);
            return;
        }

        try {
            int id = Integer.parseInt(pathInfo.substring(1));
            if (inventarioDAO.eliminar(id)) {
                JsonResponse.enviarExito(response, "Producto eliminado", null);
            } else {
                JsonResponse.enviarError(response, "No se pudo eliminar", 500);
            }
        } catch (NumberFormatException e) {
            JsonResponse.enviarError(response, "ID invalido", 400);
        }
    }

    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response) {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(HttpServletResponse.SC_OK);
    }
}