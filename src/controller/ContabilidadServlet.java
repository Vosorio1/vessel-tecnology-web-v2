package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dao.ContabilidadDAO;
import model.Transaccion;
import util.JsonResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

/**
 * API REST: Contabilidad
 * Gestion de transacciones financieras
 * Vessel Tecnology SAS
 * Evidencia: AA5-EV03
 * 
 * ENDPOINTS:
 * GET  /api/contabilidad       - Listar transacciones
 * POST /api/contabilidad       - Crear transaccion
 * GET  /api/contabilidad/resumen - Resumen financiero
 */
@WebServlet(name = "ContabilidadServlet", urlPatterns = {"/api/contabilidad/*"})
public class ContabilidadServlet extends HttpServlet {

    private ContabilidadDAO contabilidadDAO;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        contabilidadDAO = new ContabilidadDAO();
        gson = new Gson();
        System.out.println("ContabilidadServlet inicializado");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");
        String pathInfo = request.getPathInfo();

        if ("/resumen".equals(pathInfo)) {
            double ingresos = contabilidadDAO.sumarIngresos();
            double egresos = contabilidadDAO.sumarEgresos();
            double balance = ingresos - egresos;

            JsonObject resumen = new JsonObject();
            resumen.addProperty("totalIngresos", ingresos);
            resumen.addProperty("totalEgresos", egresos);
            resumen.addProperty("balance", balance);

            JsonResponse.enviarExito(response, "Resumen financiero", resumen);
        } else {
            List<Transaccion> transacciones = contabilidadDAO.listarTodos();
            JsonResponse.enviarExito(response, "Transacciones obtenidas", transacciones);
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

        Transaccion t = gson.fromJson(sb.toString(), Transaccion.class);

        if (t == null || t.getConcepto() == null) {
            JsonResponse.enviarError(response, "Datos de transaccion invalidos", 400);
            return;
        }

        if (contabilidadDAO.insertar(t)) {
            JsonResponse.enviarExito(response, "Transaccion registrada", t);
        } else {
            JsonResponse.enviarError(response, "Error al registrar transaccion", 500);
        }
    }

    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response) {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(HttpServletResponse.SC_OK);
    }
}