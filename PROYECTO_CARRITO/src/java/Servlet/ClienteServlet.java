package Servlet;

import DAO.ClienteDAO;
import Modelo.Cliente;
import Modelo.UsuarioSistema;
import java.io.IOException;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "ClienteServlet", urlPatterns = {"/ClienteServlet"})
public class ClienteServlet extends HttpServlet {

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
        ClienteDAO dao = new ClienteDAO();
        String accion = request.getParameter("accion");
        String dato = request.getParameter("dato");

        if ("eliminar".equals(accion)) {
            dao.borrar(Integer.parseInt(request.getParameter("id")));
            response.sendRedirect(request.getContextPath() + "/ClienteServlet");
            return;
        }

        if (dato != null && !dato.trim().isEmpty()) {
            request.setAttribute("clientes", dao.buscar(dato));
        } else {
            request.setAttribute("clientes", dao.obtenerTodos());
        }

        request.setAttribute("dato", dato == null ? "" : dato);
        request.getRequestDispatcher("/WEB-INF/vistas/clientes.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!sesionActiva(request, response)) {
            return;
        }

        Cliente c = new Cliente(
                0,
                request.getParameter("nombreCompleto"),
                request.getParameter("dni"),
                request.getParameter("telefono"),
                request.getParameter("correo"),
                request.getParameter("direccion"),
                "Activo",
                new Date(System.currentTimeMillis())
        );

        new ClienteDAO().crear(c);
        response.sendRedirect(request.getContextPath() + "/ClienteServlet");
    }
}