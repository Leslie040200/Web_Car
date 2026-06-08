<%@page import="java.util.List"%>
<%@page import="Modelo.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
List<Vehiculo> vehiculos = (List<Vehiculo>) request.getAttribute("vehiculos");
List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
String dato = (String) request.getAttribute("dato");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Vehículos</title>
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
        <div><h1>Registro de Vehículos</h1><p class="sub">Gestiona el inventario de vehículos del taller</p></div>
        <button class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#modalVehiculo">+ Registrar Vehículo</button>
    </div>
    <section class="panel">
        <form action="VehiculoServlet" method="get">
            <input class="form-control search" name="dato" value="<%=dato == null ? "" : dato%>" placeholder="Buscar por marca, modelo, placa o cliente...">
        </form>
    </section>
    <div class="vehicle-grid mt-4">
        <% for(Vehiculo v : vehiculos){ %>
        <div class="vehicle-card">
            <div class="vehicle-icon"><span class="material-symbols-rounded">directions_car</span></div>
            <div class="vehicle-info">
                <h3><%=v.getMarca()%> <%=v.getModelo()%></h3>
                <p><%=v.getAnio()%></p>
                <span>Placa: <b><%=v.getPlaca()%></b></span>
                <span>Cliente: <b><%=v.getCliente()%></b></span>
                <span>Kilometraje: <b><%=v.getKilometraje()%> km</b></span>
                <a href="VehiculoServlet?accion=eliminar&id=<%=v.getIdVehiculo()%>" class="btn btn-sm btn-outline-danger mt-3">Desactivar</a>
            </div>
        </div>
        <% } %>
    </div>
</main>
<div class="modal fade" id="modalVehiculo" tabindex="-1">
<div class="modal-dialog modal-lg modal-dialog-centered">
<div class="modal-content">
<form action="VehiculoServlet" method="post">
<div class="modal-header"><h5 class="modal-title">Registrar Nuevo Vehículo</h5><button type="button" class="btn-close" data-bs-dismiss="modal"></button></div>
<div class="modal-body row g-3">
    <div class="col-md-6"><label>Marca</label><input class="form-control" name="marca" required></div>
    <div class="col-md-6"><label>Modelo</label><input class="form-control" name="modelo" required></div>
    <div class="col-md-6"><label>Año</label><input class="form-control" name="anio" required></div>
    <div class="col-md-6"><label>Color</label><input class="form-control" name="color" required></div>
    <div class="col-md-6"><label>Placa</label><input class="form-control" name="placa" required></div>
    <div class="col-md-6"><label>Kilometraje</label><input class="form-control" name="kilometraje" required></div>
    <div class="col-12"><label>Cliente Asociado</label><select class="form-select" name="idCliente" required><% for(Cliente c : clientes){ %><option value="<%=c.getIdCliente()%>"><%=c.getNombreCompleto()%></option><% } %></select></div>
</div>
<div class="modal-footer"><button type="button" class="btn btn-light" data-bs-dismiss="modal">Cancelar</button><button class="btn btn-danger">Registrar Vehículo</button></div>
</form>
</div>
</div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="assets/js/app.js"></script>
</body>
</html>