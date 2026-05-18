package util;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Utilidad para generar respuestas JSON estandarizadas
 * Vessel Tecnology SAS
 * Evidencias: AA5-EV01, EV03
 */
public class JsonResponse {

    private static final Gson gson = new Gson();

    public static void enviarExito(HttpServletResponse response, String mensaje, Object data) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);

        JsonObject json = new JsonObject();
        json.addProperty("success", true);
        json.addProperty("message", mensaje);
        if (data != null) json.add("data", gson.toJsonTree(data));

        PrintWriter out = response.getWriter();
        out.print(gson.toJson(json));
        out.flush();
    }

    public static void enviarError(HttpServletResponse response, String mensaje, int codigo) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(codigo);

        JsonObject json = new JsonObject();
        json.addProperty("success", false);
        json.addProperty("error", mensaje);

        PrintWriter out = response.getWriter();
        out.print(gson.toJson(json));
        out.flush();
    }
}