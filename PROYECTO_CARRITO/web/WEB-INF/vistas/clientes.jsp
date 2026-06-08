<%@page import="java.util.List"%>
<%@page import="Modelo.Cliente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
String dato = (String) request.getAttribute("dato");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Clientes</title>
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
        <div><h1>Gestión de Clientes</h1><p class="sub">Administra la información de tus clientes</p></div>
        <button class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#modalCliente">+ Nuevo Cliente</button>
    </div>
    <section class="panel">
        <form action="ClienteServlet" method="get">
            <input class="form-control search" name="dato" value="<%=dato == null ? "" : dato%>" placeholder="Buscar por nombre, DNI o email...">
        </form>
    </section>
    <section class="panel mt-4">
        <table class="table align-middle">
            <thead><tr><th>Cliente</th><th>DNI</th><th>Contacto</th><th>Dirección</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody>
            <% for(Cliente c : clientes){ %>
                <tr>
                    <td><strong><%=c.getNombreCompleto()%></strong></td>
                    <td><%=c.getDni()%></td>
                    <td><%=c.getTelefono()%><br><span><%=c.getCorreo()%></span></td>
                    <td><%=c.getDireccion()%></td>
                    <td><span class="badge bg-success"><%=c.getEstado()%></span></td>
                    <td><a class="btn btn-sm btn-outline-danger" href="ClienteServlet?accion=eliminar&id=<%=c.getIdCliente()%>">Desactivar</a></td>
                </tr>
            <% } %>
            </tbody>
        </table>
    </section>
</main>
<div class="modal fade" id="modalCliente" tabindex="-1">
<div class="modal-dialog modal-lg modal-dialog-centered">
<div class="modal-content">
<form action="ClienteServlet" method="post">
<div class="modal-header"><h5 class="modal-title">Registrar Nuevo Cliente</h5><button type="button" class="btn-close" data-bs-dismiss="modal"></button></div>
<div class="modal-body row g-3">
    <div class="col-12"><label>Nombre Completo</label><input class="form-control" name="nombreCompleto" required></div>
    <div class="col-md-6"><label>DNI</label><input class="form-control" name="dni" required></div>
    <div class="col-md-6"><label>Teléfono</label><input class="form-control" name="telefono" required></div>
    <div class="col-12"><label>Correo Electrónico</label><input class="form-control" name="correo" required></div>
    <div class="col-12"><label>Dirección</label><textarea class="form-control" name="direccion" required></textarea></div>
</div>
<div class="modal-footer"><button type="button" class="btn btn-light" data-bs-dismiss="modal">Cancelar</button><button class="btn btn-danger">Registrar Cliente</button></div>
</form>
</div>
</div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="assets/js/app.js"></script>
</body>
</html>