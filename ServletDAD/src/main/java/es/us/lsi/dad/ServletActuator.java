package es.us.lsi.dad;



import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ServletActuator extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private Map<String, Boolean> mapaDatosActuador;

    public void init() throws ServletException {
        mapaDatosActuador = new HashMap<>();
        mapaDatosActuador.put("1", true);
        super.init();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        BufferedReader lector = req.getReader();

        Gson gson = new Gson();
        Actuator datosActuador = gson.fromJson(lector, Actuator.class);

        if (datosActuador != null && !datosActuador.getIdActuator().toString().isEmpty()) {
            mapaDatosActuador.put(datosActuador.getIdActuator().toString(), datosActuador.isActivo());
            resp.getWriter().println(gson.toJson(datosActuador));
            resp.setStatus(201); // Creado
        } else {
            resp.setStatus(400); // Solicitud incorrecta
            respuesta(resp, "Datos de actuador inválidos");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idActuador = req.getParameter("idActuator");

        if (idActuador != null && mapaDatosActuador.containsKey(idActuador)) {
            boolean estaActivo = mapaDatosActuador.get(idActuador);
            respuesta(resp, "ID de actuador: " + idActuador + ", Estado: " + (estaActivo ? "Activo" : "Inactivo"));
        } else {
            resp.setStatus(404); // No encontrado
            respuesta(resp, "Datos de actuador no encontrados");
        }
    }

    private void respuesta(HttpServletResponse resp, String msg) throws IOException {
        PrintWriter out = resp.getWriter();
        out.println("<html>");
        out.println("<body>");
        out.println("<t1>" + msg + "</t1>");
        out.println("</body>");
        out.println("</html>");
    }
}
