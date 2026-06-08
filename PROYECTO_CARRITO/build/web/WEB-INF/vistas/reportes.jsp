<%@page import="java.util.List"%>
<%@page import="Modelo.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
Dashboard d = (Dashboard) request.getAttribute("dashboard");
List<OrdenTrabajo> ordenes = (List<OrdenTrabajo>) request.getAttribute("ordenes");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Reportes</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="assets/css/main.css" rel="stylesheet">
</head>
<body>
<%@include file="menu.jsp"%>
<main class="main">
    <h1>Reportes Administrativos</h1>
    <p class="sub">Resumen general de operaciones del taller</p>
    <div class="cards">
        <div class="stat"><span class="material-symbols-rounded blue">directions_car</span><p>Vehículos Atendidos</p><h2><%=d.getVehiculosAtendidos()%></h2></div>
        <div class="stat"><span class="material-symbols-rounded red">build</span><p>Servicios Realizados</p><h2><%=d.getServiciosRealizados()%></h2></div>
        <div class="stat"><span class="material-symbols-rounded yellow">calendar_month</span><p>Citas Pendientes</p><h2><%=d.getCitasPendientes()%></h2></div>
        <div class="stat"><span class="material-symbols-rounded green">payments</span><p>Ingresos</p><h2>S/ <%=d.getIngresosMensuales()%></h2></div>
    </div>
    <section class="panel mt-4">
        <h3>Reporte de Órdenes</h3>
        <table class="table align-middle">
            <thead><tr><th>Orden</th><th>Cliente</th><th>Vehículo</th><th>Servicio</th><th>Estado</th><th>Total</th></tr></thead>
            <tbody>
            <% for(OrdenTrabajo o : ordenes){ %>
            <tr><td><%=o.getCodigo()%></td><td><%=o.getCliente()%></td><td><%=o.getVehiculo()%></td><td><%=o.getServicio()%></td><td><%=o.getEstado()%></td><td>S/ <%=o.getTotal()%></td></tr>
            <% } %>
            </tbody>
        </table>
    </section>
</main>
<script src="assets/js/app.js"></script>
</body>
</html>