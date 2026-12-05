package com.controlador;

import com.dao.UsuarioDAO;
import com.modelo.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        // Validación del lado del servidor
        if (usuario == null || usuario.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {

            request.setAttribute(
                    "error",
                    "Usuario y contraseña son obligatorios."
            );

            request.getRequestDispatcher("index.jsp")
                    .forward(request, response);

            return;
        }

        try {

            String passwordHash = convertirSHA512(password);

            UsuarioDAO dao = new UsuarioDAO();

            Usuario usuarioValidado =
                    dao.validarLogin(usuario, passwordHash);

            if (usuarioValidado != null) {

                // Crear sesión
                HttpSession sesion = request.getSession();

                sesion.setAttribute(
                        "usuario",
                        usuarioValidado
                );

                response.sendRedirect("principal.jsp");

            } else {

                request.setAttribute(
                        "error",
                        "Usuario o contraseña incorrectos."
                );

                request.getRequestDispatcher("index.jsp")
                        .forward(request, response);
            }

        } catch (Exception e) {

            request.setAttribute(
                    "error",
                    "Ocurrió un error al iniciar sesión."
            );

            request.getRequestDispatcher("index.jsp")
                    .forward(request, response);
        }
    }

    private String convertirSHA512(String texto)
            throws Exception {

        MessageDigest md =
                MessageDigest.getInstance("SHA-512");

        byte[] bytes =
                md.digest(
                        texto.getBytes(StandardCharsets.UTF_8)
                );

        StringBuilder sb = new StringBuilder();

        for (byte b : bytes) {
            sb.append(
                    String.format("%02X", b)
            );
        }

        return sb.toString();
    }
}