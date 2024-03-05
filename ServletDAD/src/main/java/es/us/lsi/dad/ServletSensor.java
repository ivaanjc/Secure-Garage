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

public class ServletSensor extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private Map<String, Double> mapaDatosSensor;

    public void init() throws ServletException {
        mapaDatosSensor = new HashMap<>();
        mapaDatosSensor.put("1", 1.0);
        super.init();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        BufferedReader lector = req.getReader();
        
        Gson gson = new Gson();
        Sensor datosSensor = gson.fromJson(lector, Sensor.class);

        if (datosSensor != null && !datosSensor.getIdSensor().toString().isEmpty()) {
            mapaDatosSensor.put(datosSensor.getIdSensor().toString(), datosSensor.getValor());
            resp.getWriter().println(gson.toJson(datosSensor));
            resp.setStatus(201); // Creado
        } else {
            resp.setStatus(400); // Solicitud incorrecta
            respuesta(resp, "Datos de sensor inválidos");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idSensor = req.getParameter("idSensor");
        
        if (idSensor != null && mapaDatosSensor.containsKey(idSensor)) {
            double valorSensor = mapaDatosSensor.get(idSensor);
            respuesta(resp, "ID de sensor: " + idSensor + ", Valor: " + valorSensor);
        } else {
            resp.setStatus(404); // No encontrado
            respuesta(resp, "Datos de sensor no encontrados");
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
