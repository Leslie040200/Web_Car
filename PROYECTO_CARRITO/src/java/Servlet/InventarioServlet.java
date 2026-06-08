package Servlet;

import DAO.RepuestoDAO;
import Modelo.Repuesto;
import Modelo.UsuarioSistema;
import java.io.IOException;
import java.math.BigDecimal;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "InventarioServlet", urlPatterns = {"/InventarioServlet"})
public class InventarioServlet extends HttpServlet {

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

        RepuestoDAO dao = new RepuestoDAO();
        String accion = request.getParameter("accion");

        if ("eliminar".equals(accion)) {
            dao.borrar(Integer.parseInt(request.getParameter("id")));
            response.sendRedirect(request.getContextPath() + "/InventarioServlet");
            return;
        }

        request.setAttribute("repuestos", dao.obtenerTodos());
        request.getRequestDispatcher("/WEB-INF/vistas/inventario.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!sesionActiva(request, response)) {
            return;
        }

        Repuesto r = new Repuesto(
                0,
                request.getParameter("nombre"),
                request.getParameter("categoria"),
                Integer.parseInt(request.getParameter("stock")),
                Integer.parseInt(request.getParameter("stockMinimo")),
                new BigDecimal(request.getParameter("precio")),
                "Activo"
        );

        new RepuestoDAO().crear(r);
        response.sendRedirect(request.getContextPath() + "/InventarioServlet");
    }
}