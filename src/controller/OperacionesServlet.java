package controller;

import com.google.gson.Gson;
import dao.OperacionesDAO;
import model.Operacion;
import util.JsonResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

/**
 * API REST: Operaciones
 * Gestion de operaciones y mantenimiento naval
 * Vessel Tecnology SAS
 * Evidencia: AA5-EV03
 * 
 * ENDPOINTS:
 * GET  /api/operaciones      - Listar operaciones
 * POST /api/operaciones      - Crear operacion
 */
@WebServlet(name = "OperacionesServlet", urlPatterns = {"/api/operaciones/*"})
public class OperacionesServlet extends HttpServlet {

    private OperacionesDAO operacionesDAO;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        operacionesDAO = new OperacionesDAO();
        gson = new Gson();
        System.out.println("OperacionesServlet inicializado");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");
        List<Operacion> operaciones = operacionesDAO.listarTodos();
        JsonResponse.enviarExito(response, "Operaciones obtenidas", operaciones);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) sb.append(line);

        Operacion o = gson.fromJson(sb.toString(), Operacion.class);

        if (o == null || o.getCodigoOperacion() == null) {
            JsonResponse.enviarError(response, "Datos de operacion invalidos", 400);
            return;
        }

        if (operacionesDAO.insertar(o)) {
            JsonResponse.enviarExito(response, "Operacion creada", o);
        } else {
            JsonResponse.enviarError(response, "Error al crear operacion", 500);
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