package com.filtros;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {
    "/principal.jsp",
    "/PacienteServlet",
    "/pacientes/*",
    "/CitaServlet",
    "/citas/*",
    "/api/*"
})
public class AutenticacionFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {
    }

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse res =
                (HttpServletResponse) response;

        HttpSession sesion =
                req.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuario") == null) {

            res.sendRedirect(
                    req.getContextPath() + "/index.jsp"
            );

            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}