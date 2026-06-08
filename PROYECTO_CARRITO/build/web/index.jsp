<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MUNDO CAR | Login</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="assets/css/main.css" rel="stylesheet">
</head>
<body class="login-page">
<div class="login-wrap">
    <div class="login-header">
        <div class="logo-box"><span class="material-symbols-rounded">directions_car</span></div>
        <div>
            <h1>MUNDO CAR</h1>
            <p>Sistema de Gestión de Taller Automotriz</p>
        </div>
    </div>
    <div class="login-panel">
        <h2>Iniciar Sesión</h2>
        <p>Ingresa tus credenciales para continuar</p>
        <% if(request.getAttribute("mensaje") != null){ %>
        <div class="alert alert-danger"><%=request.getAttribute("mensaje")%></div>
        <% } %>
        <form action="LoginServlet" method="post">
            <label>Usuario / Email</label>
            <div class="input-icon">
                <span class="material-symbols-rounded">mail</span>
                <input type="text" name="usuario" class="form-control" value="admin" required>
            </div>
            <label>Contraseña</label>
            <div class="input-icon">
                <span class="material-symbols-rounded">lock</span>
                <input type="password" name="clave" class="form-control" value="123456" required>
            </div>
            <button class="btn btn-danger w-100">Iniciar Sesión</button>
        </form>
    </div>
</div>
</body>
</html>