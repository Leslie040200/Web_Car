<%@page import="java.util.List"%>
<%@page import="Modelo.Servicio"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
List<Servicio> servicios = (List<Servicio>) request.getAttribute("servicios");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Servicios</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="assets/css/main.css" rel="stylesheet">
</head>
<body>
<%@include file="menu.jsp"%>
<main class="main">
    <div class="head-row">
        <div><h1>Gestión de Servicios</h1><p class="sub">Administra los servicios mecánicos del taller</p></div>
        <button class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#modalServicio">+ Registrar Servicio</button>
    </div>
    <div class="cards service-cards">
        <% for(Servicio s : servicios){ %>
        <div class="stat">
            <span class="material-symbols-rounded red">build</span>
            <p><%=s.getNombre()%></p>
            <h2><%=s.getTotalOrdenes()%></h2>
        </div>
        <% } %>
    </div>
    <section class="panel mt-4">
        <table class="table align-middle">
            <thead><tr><th>ID</th><th>Servicio</th><th>Descripción</th><th>Precio</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody>
            <% for(Servicio s : servicios){ %>
            <tr>
                <td>SRV-<%=s.getIdServicio()%></td>
                <td><strong><%=s.getNombre()%></strong></td>
                <td><%=s.getDescripcion()%></td>
                <td>S/ <%=s.getPrecio()%></td>
                <td><span class="badge bg-success"><%=s.getEstado()%></span></td>
                <td><a class="btn btn-sm btn-outline-danger" href="ServicioServlet?accion=eliminar&id=<%=s.getIdServicio()%>">Desactivar</a></td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </section>
</main>
<div class="modal fade" id="modalServicio" tabindex="-1">
<div class="modal-dialog modal-lg modal-dialog-centered">
<div class="modal-content">
<form action="ServicioServlet" method="post">
<div class="modal-header"><h5 class="modal-title">Registrar Servicio</h5><button type="button" class="btn-close" data-bs-dismiss="modal"></button></div>
<div class="modal-body row g-3">
    <div class="col-md-6"><label>Servicio</label><input class="form-control" name="nombre" required></div>
    <div class="col-md-6"><label>Precio</label><input class="form-control" name="precio" required></div>
    <div class="col-12"><label>Descripción</label><textarea class="form-control" name="descripcion" required></textarea></div>
</div>
<div class="modal-footer"><button type="button" class="btn btn-light" data-bs-dismiss="modal">Cancelar</button><button class="btn btn-danger">Guardar Servicio</button></div>
</form>
</div>
</div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="assets/js/app.js"></script>
</body>
</html>