package Servlet;

import DAO.*;
import Modelo.Cita;
import Modelo.UsuarioSistema;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "CitaServlet", urlPatterns = {"/CitaServlet"})
public class CitaServlet extends HttpServlet {

    private boolean sesionActiva(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession sesion = request.getSession(false);
        UsuarioSistema u = sesion == null ? null : (UsuarioSistema) sesion.getAttribute("usuarioActivo");
        if (u == null) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return false;
        }
        return true;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!sesionActiva(request, response)) {
            return;
        }

        CitaDAO dao = new CitaDAO();
        String accion = request.getParameter("accion");

        if ("atender".equals(accion)) {
            dao.cambiarEstado(Integer.parseInt(request.getParameter("id")), "Atendida");
            response.sendRedirect(request.getContextPath() + "/CitaServlet");
            return;
        }

        request.setAttribute("citas", dao.obtenerTodos());
        request.setAttribute("clientes", new ClienteDAO().obtenerTodos());
        request.setAttribute("vehiculos", new VehiculoDAO().obtenerTodos());
        request.setAttribute("servicios", new ServicioDAO().obtenerTodos());
        request.getRequestDispatcher("/WEB-INF/vistas/citas.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!sesionActiva(request, response)) {
            return;
        }

        Cita c = new Cita(
                0,
                Integer.parseInt(request.getParameter("idCliente")),
                Integer.parseInt(request.getParameter("idVehiculo")),
                Integer.parseInt(request.getParameter("idServicio")),
                "",
                "",
                "",
                Date.valueOf(request.getParameter("fecha")),
                Time.valueOf(request.getParameter("hora") + ":00"),
                "Pendiente",
                request.getParameter("observacion")
        );

        new CitaDAO().crear(c);
        response.sendRedirect(request.getContextPath() + "/CitaServlet");
    }
}