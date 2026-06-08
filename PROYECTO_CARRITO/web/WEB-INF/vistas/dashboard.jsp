<%@page import="java.util.List"%>
<%@page import="Modelo.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
Dashboard d = (Dashboard) request.getAttribute("dashboard");
List<OrdenTrabajo> ordenes = (List<OrdenTrabajo>) request.getAttribute("ordenes");
List<Cita> citas = (List<Cita>) request.getAttribute("citas");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Dashboard</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="assets/css/main.css" rel="stylesheet">
</head>
<body>
<%@include file="menu.jsp"%>
<main class="main">
    <h1>Dashboard</h1>
    <p class="sub">Bienvenido al sistema de gestión MUNDO CAR</p>
    <div class="cards">
        <div class="stat"><span class="material-symbols-rounded blue">directions_car</span><p>Vehículos Atendidos</p><h2><%=d.getVehiculosAtendidos()%></h2></div>
        <div class="stat"><span class="material-symbols-rounded red">build</span><p>Servicios Realizados</p><h2><%=d.getServiciosRealizados()%></h2></div>
        <div class="stat"><span class="material-symbols-rounded yellow">calendar_month</span><p>Citas Pendientes</p><h2><%=d.getCitasPendientes()%></h2></div>
        <div class="stat"><span class="material-symbols-rounded green">inventory_2</span><p>Stock de Repuestos</p><h2><%=d.getStockRepuestos()%></h2></div>
    </div>
    <div class="grid-2">
        <section class="panel">
            <h3>Ingresos Mensuales</h3>
            <div class="chart-line">
                <svg viewBox="0 0 600 260">
                    <polyline points="20,200 120,170 220,185 320,120 430,150 560,90"></polyline>
                    <circle cx="20" cy="200" r="6"></circle><circle cx="120" cy="170" r="6"></circle><circle cx="220" cy="185" r="6"></circle><circle cx="320" cy="120" r="6"></circle><circle cx="430" cy="150" r="6"></circle><circle cx="560" cy="90" r="6"></circle>
                </svg>
            </div>
            <h4 class="money">S/ <%=d.getIngresosMensuales()%></h4>
        </section>
        <section class="panel">
            <h3>Distribución de Servicios</h3>
            <div class="pie"></div>
            <div class="legend">
                <span>Cambio de Aceite 35%</span>
                <span>Frenos 25%</span>
                <span>Suspensión 20%</span>
                <span>Motor 15%</span>
            </div>
        </section>
    </div>
    <div class="grid-2 mt-4">
        <section class="panel">
            <h3>Últimas Órdenes de Trabajo</h3>
            <table class="table align-middle">
                <thead><tr><th>Orden</th><th>Cliente</th><th>Vehículo</th><th>Servicio</th><th>Estado</th></tr></thead>
                <tbody>
                <% for(OrdenTrabajo o : ordenes){ %>
                    <tr><td><%=o.getCodigo()%></td><td><%=o.getCliente()%></td><td><%=o.getVehiculo()%></td><td><%=o.getServicio()%></td><td><span class="badge bg-dark"><%=o.getEstado()%></span></td></tr>
                <% } %>
                </tbody>
            </table>
        </section>
        <section class="panel">
            <h3>Citas de Hoy</h3>
            <% int totalCitas = 0; for(Cita c : citas){ if(totalCitas < 4){ totalCitas++; %>
            <div class="appointment">
                <div><small>Hora</small><strong><%=c.getHora()%></strong></div>
                <div><b><%=c.getCliente()%></b><span><%=c.getVehiculo()%></span><span><%=c.getServicio()%></span></div>
            </div>
            <% }} %>
        </section>
    </div>
</main>
<script src="assets/js/app.js"></script>
</body>
</html>