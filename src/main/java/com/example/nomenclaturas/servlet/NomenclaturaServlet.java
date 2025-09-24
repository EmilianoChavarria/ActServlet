package com.example.nomenclaturas.servlet;

import com.example.nomenclaturas.dao.NomenclaturaDAO;
import com.example.nomenclaturas.models.Nomenclatura;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class NomenclaturaServlet extends HttpServlet {
    private NomenclaturaDAO dao = new NomenclaturaDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int idGeneracion = Integer.parseInt(req.getParameter("idGeneracion"));
        List<Nomenclatura> lista = dao.listarPorGeneracion(idGeneracion);
        req.setAttribute("idGeneracion", idGeneracion);
        req.setAttribute("nomenclaturas", lista);
        req.getRequestDispatcher("nomenclaturas.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("add".equals(action)) {
            Nomenclatura n = new Nomenclatura();
            n.setNombre(req.getParameter("nombre"));
            n.setCalificacion(Double.parseDouble(req.getParameter("calificacion")));
            n.setIdGeneracion(Integer.parseInt(req.getParameter("idGeneracion")));
            dao.agregar(n);
        } else if ("edit".equals(action)) {
            Nomenclatura n = new Nomenclatura();
            n.setIdNomenclatura(Integer.parseInt(req.getParameter("idNomenclatura")));
            n.setNombre(req.getParameter("nombre"));
            n.setCalificacion(Double.parseDouble(req.getParameter("calificacion")));
            dao.actualizar(n);
        }
        resp.sendRedirect("NomenclaturaServlet?idGeneracion=" + req.getParameter("idGeneracion"));
    }
}
