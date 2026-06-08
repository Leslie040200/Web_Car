<%@page import="java.util.List"%>
<%@page import="Modelo.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
List<Cita> citas = (List<Cita>) request.getAttribute("citas");
List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
List<Vehiculo> vehiculos = (List<Vehiculo>) request.getAttribute("vehiculos");
List<Servicio> servicios = (List<Servicio>) request.getAttribute("servicios");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Citas</title>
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
        <div><h1>Programación de Citas</h1><p class="sub">Agenda y seguimiento de atenciones</p></div>
        <button class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#modalCita">+ Nueva Cita</button>
    </div>
    <section class="panel">
        <table class="table align-middle">
            <thead><tr><th>Fecha</th><th>Hora</th><th>Cliente</th><th>Vehículo</th><th>Servicio</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody>
            <% for(Cita c : citas){ %>
            <tr>
                <td><%=c.getFecha()%></td>
                <td><%=c.getHora()%></td>
                <td><strong><%=c.getCliente()%></strong></td>
                <td><%=c.getVehiculo()%></td>
                <td><%=c.getServicio()%></td>
                <td><span class="badge bg-dark"><%=c.getEstado()%></span></td>
                <td><a class="btn btn-sm btn-outline-danger" href="CitaServlet?accion=atender&id=<%=c.getIdCita()%>">Atender</a></td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </section>
</main>
<div class="modal fade" id="modalCita" tabindex="-1">
<div class="modal-dialog modal-lg modal-dialog-centered">
<div class="modal-content">
<form action="CitaServlet" method="post">
<div class="modal-header"><h5 class="modal-title">Registrar Cita</h5><button type="button" class="btn-close" data-bs-dismiss="modal"></button></div>
<div class="modal-body row g-3">
    <div class="col-md-6"><label>Cliente</label><select class="form-select" name="idCliente" required><% for(Cliente c : clientes){ %><option value="<%=c.getIdCliente()%>"><%=c.getNombreCompleto()%></option><% } %></select></div>
    <div class="col-md-6"><label>Vehículo</label><select class="form-select" name="idVehiculo" required><% for(Vehiculo v : vehiculos){ %><option value="<%=v.getIdVehiculo()%>"><%=v.getNombreVehiculo()%></option><% } %></select></div>
    <div class="col-md-6"><label>Servicio</label><select class="form-select" name="idServicio" required><% for(Servicio s : servicios){ %><option value="<%=s.getIdServicio()%>"><%=s.getNombre()%></option><% } %></select></div>
    <div class="col-md-3"><label>Fecha</label><input type="date" class="form-control" name="fecha" required></div>
    <div class="col-md-3"><label>Hora</label><input type="time" class="form-control" name="hora" required></div>
    <div class="col-12"><label>Observación</label><textarea class="form-control" name="observacion" required></textarea></div>
</div>
<div class="modal-footer"><button type="button" class="btn btn-light" data-bs-dismiss="modal">Cancelar</button><button class="btn btn-danger">Guardar Cita</button></div>
</form>
</div>
</div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="assets/js/app.js"></script>
</body>
</html>