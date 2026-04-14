<%-- 
    Document   : index
    Created on : 08-12-2021, 12:51:40 AM
    Author     : PC
--%>

<%@page import="Modelo.Persona"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.0/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
        <title>Ingreso al Sistema</title>
        <link href="CSS/estilos.css" rel="stylesheet" type="text/css"/>
    </head>
    <body id="log">
        <!-- SWEET ALERT -->
        <script src="//cdn.jsdelivr.net/npm/sweetalert2@11"></script>
         <%Persona p = new Persona(); %>
        <div class="container col-lg-3">
            <form action="Controlador" method="post">
                <div class="form-group text-center">
                    <img src="img/imagewhite.png" height="80" width="80"/>
                    <p><strong>Ingrese Credenciales de Acceso</strong></p>
                </div>
                <div class="form-group">
                    <label>Login: </label>
                    <input class="form-control" type="text" name="txtLogin" placeholder="Ingrese su Login aquí..." required>
                </div>
                <div class="form-group">
                    <label>Password</label>
                    <input class="form-control" type="password" name="txtPassword" placeholder="Ingrese su Password aquí..." required>
                </div>
                <br>
                <input class="btn btn-dark" type="submit" name="accion" id="buting" value="Ingresar"><br>
                <%
                    if (request.getParameter("txtLogin") != null || request.getParameter("txtPassword") != null) {
                        if (request.getParameter("txtLogin").isEmpty() || request.getParameter("txtPassword").isEmpty()) {
                            out.println("Usuario o contraseña vacíos!");
                            request.getSession().setAttribute("Logueado", null);
                        } else {
                            p = (Persona) request.getSession().getAttribute("persona");
                            if (p.getIdUsuario() <= 0) {
                                out.println("Usuario o contraseña incorrectos!");
                                request.getSession().setAttribute("Logueado", null);
                            } 
                        }
                    }

                %>
            </form>
        </div>
    </body>
</html>
