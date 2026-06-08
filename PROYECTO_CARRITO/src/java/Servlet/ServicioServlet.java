package Servlet;

import DAO.ServicioDAO;
import Modelo.Servicio;
import Modelo.UsuarioSistema;
import java.io.IOException;
import java.math.BigDecimal;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "ServicioServlet", urlPatterns = {"/ServicioServlet"})
public class ServicioServlet extends HttpServlet {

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

        ServicioDAO dao = new ServicioDAO();
        String accion = request.getParameter("accion");

        if ("eliminar".equals(accion)) {
            dao.borrar(Integer.parseInt(request.getParameter("id")));
            response.sendRedirect(request.getContextPath() + "/ServicioServlet");
            return;
        }

        request.setAttribute("servicios", dao.obtenerTodos());
        request.getRequestDispatcher("/WEB-INF/vistas/servicios.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!sesionActiva(request, response)) {
            return;
        }

        Servicio s = new Servicio(
                0,
                request.getParameter("nombre"),
                request.getParameter("descripcion"),
                new BigDecimal(request.getParameter("precio")),
                "Activo",
                0
        );

        new ServicioDAO().crear(s);
        response.sendRedirect(request.getContextPath() + "/ServicioServlet");
    }
}