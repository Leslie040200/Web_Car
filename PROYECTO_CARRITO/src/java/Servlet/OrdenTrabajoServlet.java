package Servlet;

import DAO.*;
import Modelo.OrdenTrabajo;
import Modelo.UsuarioSistema;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "OrdenTrabajoServlet", urlPatterns = {"/OrdenTrabajoServlet"})
public class OrdenTrabajoServlet extends HttpServlet {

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

        request.setAttribute("ordenes", new OrdenTrabajoDAO().obtenerTodos());
        request.setAttribute("clientes", new ClienteDAO().obtenerTodos());
        request.setAttribute("vehiculos", new VehiculoDAO().obtenerTodos());
        request.setAttribute("servicios", new ServicioDAO().obtenerTodos());
        request.setAttribute("mecanicos", new MecanicoDAO().obtenerTodos());
        request.getRequestDispatcher("/WEB-INF/vistas/ordenes.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!sesionActiva(request, response)) {
            return;
        }

        String codigo = "ORD-" + System.currentTimeMillis();

        OrdenTrabajo o = new OrdenTrabajo(
                0,
                codigo,
                Integer.parseInt(request.getParameter("idCliente")),
                Integer.parseInt(request.getParameter("idVehiculo")),
                Integer.parseInt(request.getParameter("idServicio")),
                Integer.parseInt(request.getParameter("idMecanico")),
                "",
                "",
                "",
                "",
                Date.valueOf(request.getParameter("fechaIngreso")),
                Date.valueOf(request.getParameter("fechaEntrega")),
                request.getParameter("estado"),
                new BigDecimal(request.getParameter("total")),
                request.getParameter("observacion")
        );

        new OrdenTrabajoDAO().crear(o);
        response.sendRedirect(request.getContextPath() + "/OrdenTrabajoServlet");
    }
}