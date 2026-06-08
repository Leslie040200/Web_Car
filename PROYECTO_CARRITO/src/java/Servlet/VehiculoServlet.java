package Servlet;

import DAO.ClienteDAO;
import DAO.VehiculoDAO;
import Modelo.UsuarioSistema;
import Modelo.Vehiculo;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "VehiculoServlet", urlPatterns = {"/VehiculoServlet"})
public class VehiculoServlet extends HttpServlet {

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

        VehiculoDAO dao = new VehiculoDAO();
        String accion = request.getParameter("accion");
        String dato = request.getParameter("dato");

        if ("eliminar".equals(accion)) {
            dao.borrar(Integer.parseInt(request.getParameter("id")));
            response.sendRedirect(request.getContextPath() + "/VehiculoServlet");
            return;
        }

        if (dato != null && !dato.trim().isEmpty()) {
            request.setAttribute("vehiculos", dao.buscar(dato));
        } else {
            request.setAttribute("vehiculos", dao.obtenerTodos());
        }

        request.setAttribute("clientes", new ClienteDAO().obtenerTodos());
        request.setAttribute("dato", dato == null ? "" : dato);
        request.getRequestDispatcher("/WEB-INF/vistas/vehiculos.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!sesionActiva(request, response)) {
            return;
        }

        Vehiculo v = new Vehiculo(
                0,
                Integer.parseInt(request.getParameter("idCliente")),
                "",
                request.getParameter("marca"),
                request.getParameter("modelo"),
                Integer.parseInt(request.getParameter("anio")),
                request.getParameter("color"),
                request.getParameter("placa"),
                Integer.parseInt(request.getParameter("kilometraje")),
                "Activo"
        );

        new VehiculoDAO().crear(v);
        response.sendRedirect(request.getContextPath() + "/VehiculoServlet");
    }
}