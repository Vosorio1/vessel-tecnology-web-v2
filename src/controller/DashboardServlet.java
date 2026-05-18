package controller;

import com.google.gson.JsonObject;
import dao.InventarioDAO;
import dao.ContabilidadDAO;
import dao.OperacionesDAO;
import util.JsonResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * API REST: Dashboard Consolidado
 * Integra datos de Inventario, Contabilidad y Operaciones
 * Vessel Tecnology SAS
 * Evidencia: AA5-EV03
 * 
 * ENDPOINT:
 * GET /api/dashboard - Metricas consolidadas del sistema
 */
@WebServlet(name = "DashboardServlet", urlPatterns = {"/api/dashboard"})
public class DashboardServlet extends HttpServlet {

    private InventarioDAO inventarioDAO;
    private ContabilidadDAO contabilidadDAO;
    private OperacionesDAO operacionesDAO;

    @Override
    public void init() throws ServletException {
        inventarioDAO = new InventarioDAO();
        contabilidadDAO = new ContabilidadDAO();
        operacionesDAO = new OperacionesDAO();
        System.out.println("DashboardServlet inicializado - Panel consolidado listo");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");

        JsonObject dashboard = new JsonObject();

        JsonObject inventario = new JsonObject();
        inventario.addProperty("totalProductos", inventarioDAO.contarProductos());
        inventario.addProperty("productosBajoStock", inventarioDAO.contarBajoStock());
        dashboard.add("inventario", inventario);

        JsonObject contabilidad = new JsonObject();
        double ingresos = contabilidadDAO.sumarIngresos();
        double egresos = contabilidadDAO.sumarEgresos();
        contabilidad.addProperty("totalIngresos", ingresos);
        contabilidad.addProperty("totalEgresos", egresos);
        contabilidad.addProperty("balance", ingresos - egresos);
        dashboard.add("contabilidad", contabilidad);

        JsonObject operaciones = new JsonObject();
        operaciones.addProperty("activas", operacionesDAO.contarActivas());
        operaciones.addProperty("completadas", operacionesDAO.contarCompletadas());
        dashboard.add("operaciones", operaciones);

        dashboard.addProperty("empresa", "Vessel Tecnology SAS");
        dashboard.addProperty("sistema", "Sistema Integrado de Gestion");
        dashboard.addProperty("version", "1.0");

        JsonResponse.enviarExito(response, "Dashboard consolidado cargado", dashboard);
    }

    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response) {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(HttpServletResponse.SC_OK);
    }
}