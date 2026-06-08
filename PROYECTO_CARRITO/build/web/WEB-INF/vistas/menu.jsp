<%@page import="Modelo.UsuarioSistema"%>
<%
UsuarioSistema usuarioActivo = (UsuarioSistema) session.getAttribute("usuarioActivo");
String _paginaMenu = request.getRequestURI();
%>
<aside class="sidebar">
    <div class="brand"><span class="material-symbols-rounded">directions_car</span> MUNDO CAR</div>
    <nav>
        <a class="<%=_paginaMenu.contains("dashboard") ? "active" : ""%>" href="<%=request.getContextPath()%>/DashboardServlet"><span class="material-symbols-rounded">dashboard</span>Dashboard</a>
        <a class="<%=_paginaMenu.contains("clientes") ? "active" : ""%>" href="<%=request.getContextPath()%>/ClienteServlet"><span class="material-symbols-rounded">groups</span>Clientes</a>
        <a class="<%=_paginaMenu.contains("vehiculos") ? "active" : ""%>" href="<%=request.getContextPath()%>/VehiculoServlet"><span class="material-symbols-rounded">directions_car</span>Vehículos</a>
        <a class="<%=_paginaMenu.contains("servicios") ? "active" : ""%>" href="<%=request.getContextPath()%>/ServicioServlet"><span class="material-symbols-rounded">build</span>Servicios</a>
        <a class="<%=_paginaMenu.contains("ordenes") ? "active" : ""%>" href="<%=request.getContextPath()%>/OrdenTrabajoServlet"><span class="material-symbols-rounded">assignment</span>Órdenes</a>
        <a class="<%=_paginaMenu.contains("inventario") ? "active" : ""%>" href="<%=request.getContextPath()%>/InventarioServlet"><span class="material-symbols-rounded">inventory_2</span>Inventario</a>
        <a class="<%=_paginaMenu.contains("citas") ? "active" : ""%>" href="<%=request.getContextPath()%>/CitaServlet"><span class="material-symbols-rounded">calendar_month</span>Citas</a>
        <a class="<%=_paginaMenu.contains("reportes") ? "active" : ""%>" href="<%=request.getContextPath()%>/ReporteServlet"><span class="material-symbols-rounded">bar_chart</span>Reportes</a>
    </nav>
    <div class="user-box">
        <div class="avatar"><span class="material-symbols-rounded">person</span></div>
        <div>
            <strong><%=usuarioActivo.getNombre()%></strong>
            <small><%=usuarioActivo.getCorreo()%></small>
        </div>
    </div>
</aside>
<header class="topbar">
    <div></div>
    <div class="top-icons">
        <span class="material-symbols-rounded">notifications</span>
        <span class="material-symbols-rounded">settings</span>
        <a href="<%=request.getContextPath()%>/LogoutServlet"><span class="material-symbols-rounded">logout</span></a>
    </div>
</header>