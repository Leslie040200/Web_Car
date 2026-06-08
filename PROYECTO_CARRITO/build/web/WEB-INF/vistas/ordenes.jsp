<%@page import="java.util.List"%>
<%@page import="Modelo.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
List<OrdenTrabajo> ordenes = (List<OrdenTrabajo>) request.getAttribute("ordenes");
List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
List<Vehiculo> vehiculos = (List<Vehiculo>) request.getAttribute("vehiculos");
List<Servicio> servicios = (List<Servicio>) request.getAttribute("servicios");
List<Mecanico> mecanicos = (List<Mecanico>) request.getAttribute("mecanicos");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Órdenes</title>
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
        <div><h1>Órdenes de Trabajo</h1><p class="sub">Registro y seguimiento de servicios técnicos</p></div>
        <button class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#modalOrden">+ Nueva Orden</button>
    </div>
    <section class="panel">
        <table class="table align-middle">
            <thead><tr><th>Orden</th><th>Cliente</th><th>Vehículo</th><th>Servicio</th><th>Mecánico</th><th>Fechas</th><th>Total</th><th>Estado</th></tr></thead>
            <tbody>
            <% for(OrdenTrabajo o : ordenes){ %>
            <tr>
                <td><strong><%=o.getCodigo()%></strong></td>
                <td><%=o.getCliente()%></td>
                <td><%=o.getVehiculo()%></td>
                <td><%=o.getServicio()%></td>
                <td><%=o.getMecanico()%></td>
                <td>Ingreso: <%=o.getFechaIngreso()%><br>Entrega: <%=o.getFechaEntrega()%></td>
                <td>S/ <%=o.getTotal()%></td>
                <td><span class="badge bg-dark"><%=o.getEstado()%></span></td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </section>
</main>
<div class="modal fade" id="modalOrden" tabindex="-1">
<div class="modal-dialog modal-xl modal-dialog-centered">
<div class="modal-content">
<form action="OrdenTrabajoServlet" method="post">
<div class="modal-header"><h5 class="modal-title">Registrar Orden de Trabajo</h5><button type="button" class="btn-close" data-bs-dismiss="modal"></button></div>
<div class="modal-body row g-3">
    <div class="col-md-6"><label>Cliente</label><select class="form-select" name="idCliente" required><% for(Cliente c : clientes){ %><option value="<%=c.getIdCliente()%>"><%=c.getNombreCompleto()%></option><% } %></select></div>
    <div class="col-md-6"><label>Vehículo</label><select class="form-select" name="idVehiculo" required><% for(Vehiculo v : vehiculos){ %><option value="<%=v.getIdVehiculo()%>"><%=v.getNombreVehiculo()%></option><% } %></select></div>
    <div class="col-md-6"><label>Servicio</label><select class="form-select" name="idServicio" required><% for(Servicio s : servicios){ %><option value="<%=s.getIdServicio()%>"><%=s.getNombre()%></option><% } %></select></div>
    <div class="col-md-6"><label>Mecánico</label><select class="form-select" name="idMecanico" required><% for(Mecanico m : mecanicos){ %><option value="<%=m.getIdMecanico()%>"><%=m.getNombre()%></option><% } %></select></div>
    <div class="col-md-3"><label>Fecha Ingreso</label><input type="date" class="form-control" name="fechaIngreso" required></div>
    <div class="col-md-3"><label>Fecha Entrega</label><input type="date" class="form-control" name="fechaEntrega" required></div>
    <div class="col-md-3"><label>Total</label><input class="form-control" name="total" required></div>
    <div class="col-md-3"><label>Estado</label><select class="form-select" name="estado"><option>Pendiente</option><option>En proceso</option><option>Finalizado</option></select></div>
    <div class="col-12"><label>Observación</label><textarea class="form-control" name="observacion" required></textarea></div>
</div>
<div class="modal-footer"><button type="button" class="btn btn-light" data-bs-dismiss="modal">Cancelar</button><button class="btn btn-danger">Guardar Orden</button></div>
</form>
</div>
</div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="assets/js/app.js"></script>
</body>
</html>