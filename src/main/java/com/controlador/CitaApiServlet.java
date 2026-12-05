package com.controlador;

import com.dao.CitaDAO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.modelo.Cita;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.sql.Date;
import java.sql.Time;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;

@WebServlet(name = "CitaApiServlet", urlPatterns = {"/api/citas/*"})
public class CitaApiServlet extends HttpServlet {

    private final CitaDAO citaDAO = new CitaDAO();

    private final Gson gson =
            new GsonBuilder()
                    .setDateFormat("yyyy-MM-dd")
                    .create();

    private void prepararRespuesta(HttpServletResponse response) {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        prepararRespuesta(response);

        try {

            String path =
                    request.getPathInfo();

            // GET /api/citas
            if (path == null
                    || path.equals("/")
                    || path.isEmpty()) {

                response.setStatus(
                        HttpServletResponse.SC_OK
                );

                response.getWriter().write(
                        gson.toJson(
                                citaDAO.listar()
                        )
                );

                return;
            }

            // GET /api/citas/1

            int id =
                    obtenerId(path);

            Cita cita =
                    citaDAO.obtenerPorId(id);

            if (cita == null) {

                response.setStatus(
                        HttpServletResponse.SC_NOT_FOUND
                );

                response.getWriter().write(
                        "{\"mensaje\":\"Cita no encontrada\"}"
                );

                return;
            }

            response.setStatus(
                    HttpServletResponse.SC_OK
            );

            response.getWriter().write(
                    gson.toJson(cita)
            );

        } catch (Exception e) {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
            );

            response.getWriter().write(
                    "{\"mensaje\":\"Solicitud incorrecta\"}"
            );
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        prepararRespuesta(response);

        try {

            Cita cita =
                    leerCita(request);

            if (!citaValida(cita)) {

                response.setStatus(
                        HttpServletResponse.SC_BAD_REQUEST
                );

                response.getWriter().write(
                        "{\"mensaje\":\"Datos incompletos\"}"
                );

                return;
            }

            if (cita.getEstado() == null
                    || cita.getEstado().trim().isEmpty()) {

                cita.setEstado("PENDIENTE");
            }

            boolean creado =
                    citaDAO.insertar(cita);

            if (creado) {

                response.setStatus(
                        HttpServletResponse.SC_CREATED
                );

                response.getWriter().write(
                        "{\"mensaje\":\"Cita creada correctamente\"}"
                );

            } else {

                response.setStatus(
                        HttpServletResponse.SC_BAD_REQUEST
                );

                response.getWriter().write(
                        "{\"mensaje\":\"No se pudo crear la cita\"}"
                );
            }

        } catch (Exception e) {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
            );

            response.getWriter().write(
                    "{\"mensaje\":\"JSON o datos inválidos\"}"
            );
        }
    }

    @Override
    protected void doPut(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        prepararRespuesta(response);

        try {

            int id =
                    obtenerId(
                            request.getPathInfo()
                    );

            Cita existente =
                    citaDAO.obtenerPorId(id);

            if (existente == null) {

                response.setStatus(
                        HttpServletResponse.SC_NOT_FOUND
                );

                response.getWriter().write(
                        "{\"mensaje\":\"Cita no encontrada\"}"
                );

                return;
            }

            Cita cita =
                    leerCita(request);

            if (!citaValida(cita)) {

                response.setStatus(
                        HttpServletResponse.SC_BAD_REQUEST
                );

                response.getWriter().write(
                        "{\"mensaje\":\"Datos incompletos\"}"
                );

                return;
            }

            cita.setIdCita(id);

            boolean actualizado =
                    citaDAO.actualizar(cita);

            if (actualizado) {

                response.setStatus(
                        HttpServletResponse.SC_OK
                );

                response.getWriter().write(
                        "{\"mensaje\":\"Cita actualizada correctamente\"}"
                );

            } else {

                response.setStatus(
                        HttpServletResponse.SC_BAD_REQUEST
                );

                response.getWriter().write(
                        "{\"mensaje\":\"No se pudo actualizar la cita\"}"
                );
            }

        } catch (Exception e) {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
            );

            response.getWriter().write(
                    "{\"mensaje\":\"Solicitud incorrecta\"}"
            );
        }
    }

    @Override
    protected void doDelete(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        prepararRespuesta(response);

        try {

            int id =
                    obtenerId(
                            request.getPathInfo()
                    );

            Cita cita =
                    citaDAO.obtenerPorId(id);

            if (cita == null) {

                response.setStatus(
                        HttpServletResponse.SC_NOT_FOUND
                );

                response.getWriter().write(
                        "{\"mensaje\":\"Cita no encontrada\"}"
                );

                return;
            }

            boolean cancelada =
                    citaDAO.cancelar(id);

            if (cancelada) {

                response.setStatus(
                        HttpServletResponse.SC_OK
                );

                response.getWriter().write(
                        "{\"mensaje\":\"Cita cancelada correctamente\"}"
                );

            } else {

                response.setStatus(
                        HttpServletResponse.SC_BAD_REQUEST
                );

                response.getWriter().write(
                        "{\"mensaje\":\"No se pudo cancelar la cita\"}"
                );
            }

        } catch (Exception e) {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
            );

            response.getWriter().write(
                    "{\"mensaje\":\"Solicitud incorrecta\"}"
            );
        }
    }

    private int obtenerId(String path) {

        if (path == null
                || path.equals("/")
                || path.trim().isEmpty()) {

            throw new IllegalArgumentException();
        }

        String valor
                = path.replace("/", "");

        return Integer.parseInt(valor);
    }

    private Cita leerCita(
            HttpServletRequest request)
            throws IOException {

        JsonObject json
                = JsonParser.parseReader(
                        request.getReader()
                ).getAsJsonObject();

        Cita cita = new Cita();

        cita.setIdPaciente(
                json.get("idPaciente").getAsInt()
        );

        cita.setIdMedico(
                json.get("idMedico").getAsInt()
        );

        cita.setFecha(
                Date.valueOf(
                        json.get("fecha").getAsString()
                )
        );

        String hora
                = json.get("hora").getAsString();

        // La API recibirá la hora como HH:mm o HH:mm:ss
        if (hora.length() == 5) {
            hora += ":00";
        }

        cita.setHora(
                Time.valueOf(hora)
        );

        cita.setMotivo(
                json.get("motivo").getAsString()
        );

        if (json.has("estado")
                && !json.get("estado").isJsonNull()) {

            cita.setEstado(
                    json.get("estado").getAsString()
            );

        } else {

            cita.setEstado("PENDIENTE");
        }

        return cita;
    }

    private boolean citaValida(Cita cita) {

        return cita != null
                && cita.getIdPaciente() > 0
                && cita.getIdMedico() > 0
                && cita.getFecha() != null
                && cita.getHora() != null
                && cita.getMotivo() != null
                && !cita.getMotivo().trim().isEmpty();
    }
}
