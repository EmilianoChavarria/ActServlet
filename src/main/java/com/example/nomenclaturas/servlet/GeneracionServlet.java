package com.example.nomenclaturas.servlet;

import com.example.nomenclaturas.dao.GeneracionDAO;
import com.example.nomenclaturas.models.Generacion;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class GeneracionServlet extends HttpServlet {
    private GeneracionDAO dao = new GeneracionDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Generacion> generaciones = dao.listar();
        req.setAttribute("generaciones", generaciones);
        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
}
