<%@page import="java.util.List"%>
<%@page import="Modelo.Repuesto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
List<Repuesto> repuestos = (List<Repuesto>) request.getAttribute("repuestos");
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Inventario</title>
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
        <div><h1>Inventario de Repuestos</h1><p class="sub">Control de stock y repuestos disponibles</p></div>
        <button class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#modalRepuesto">+ Nuevo Repuesto</button>
    </div>
    <section class="panel">
        <table class="table align-middle">
            <thead><tr><th>Repuesto</th><th>Categoría</th><th>Stock</th><th>Mínimo</th><th>Precio</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody>
            <% for(Repuesto r : repuestos){ %>
            <tr>
                <td><strong><%=r.getNombre()%></strong></td>
                <td><%=r.getCategoria()%></td>
                <td><%=r.getStock()%></td>
                <td><%=r.getStockMinimo()%></td>
                <td>S/ <%=r.getPrecio()%></td>
                <td><span class="badge <%=r.getStock() <= r.getStockMinimo() ? "bg-warning text-dark" : "bg-success"%>"><%=r.getEstado()%></span></td>
                <td><a class="btn btn-sm btn-outline-danger" href="InventarioServlet?accion=eliminar&id=<%=r.getIdRepuesto()%>">Desactivar</a></td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </section>
</main>
<div class="modal fade" id="modalRepuesto" tabindex="-1">
<div class="modal-dialog modal-lg modal-dialog-centered">
<div class="modal-content">
<form action="InventarioServlet" method="post">
<div class="modal-header"><h5 class="modal-title">Registrar Repuesto</h5><button type="button" class="btn-close" data-bs-dismiss="modal"></button></div>
<div class="modal-body row g-3">
    <div class="col-md-6"><label>Nombre</label><input class="form-control" name="nombre" required></div>
    <div class="col-md-6"><label>Categoría</label><input class="form-control" name="categoria" required></div>
    <div class="col-md-4"><label>Stock</label><input class="form-control" name="stock" required></div>
    <div class="col-md-4"><label>Stock mínimo</label><input class="form-control" name="stockMinimo" required></div>
    <div class="col-md-4"><label>Precio</label><input class="form-control" name="precio" required></div>
</div>
<div class="modal-footer"><button type="button" class="btn btn-light" data-bs-dismiss="modal">Cancelar</button><button class="btn btn-danger">Guardar Repuesto</button></div>
</form>
</div>
</div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="assets/js/app.js"></script>
</body>
</html>