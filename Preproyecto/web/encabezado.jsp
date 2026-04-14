<%-- 
    Document   : encabezado
    Created on : 08-29-2021, 10:28:12 AM
    Author     : PC
--%>

<%@page import="java.sql.ResultSet"%>
<%@page import="Modelo.Persona"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (request.getSession().getAttribute("Logueado") == null) {
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
    Persona p = new Persona();
    p = (Persona) request.getSession().getAttribute("persona");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.0/dist/css/bootstrap.min.css" rel="stylesheet"  crossorigin="anonymous">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.5.0/font/bootstrap-icons.css"> 
        <link rel="stylesheet" href="https://pro.fontawesome.com/releases/v5.10.0/css/all.css" integrity="sha384-AYmEC3Yw5cVb3ZcuHtOA93w35dYTsvhLPVnYs9eStHfGJvOvKxVfELGroGkvsg+p" crossorigin="anonymous"/>
        <link rel="stylesheet" type="text/css" href="CSS/estilosmenu.css">
        <!--BIBLIOTECA PARA BOTONES DE EXPORTACION DE DATATABLES-->
        <link rel="stylesheet" href="https://cdn.datatables.net/buttons/2.0.1/css/buttons.dataTables.min.css"> 
        <style>
            .dataTables_filter {
                float: right !important;
            }
        </style>
        
    </head>
    <body style="background: #E7E9EB; overflow-y: hidden; overflow-x: hidden;">
        <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.10.2/dist/umd/popper.min.js" integrity="sha384-7+zCNj/IqJ95wo16oMtfsKbZ9ccEh31eOz1HGyDuCQ6wgnyJNSYdrPa03rtR1zdB" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.min.js" integrity="sha384-QJHtvGhmr9XOIpI6YVutG+2QOK9T+ZnN4kzFN1RtK3zEFEIsxhlmWl5/YESvpZ13" crossorigin="anonymous"></script>
        <script src="https://code.iconify.design/2/2.0.3/iconify.min.js"></script>
        <!-- SWEET ALERT -->
        <script src="//cdn.jsdelivr.net/npm/sweetalert2@11"></script>
        <!--CDN JQUERY y DATATABLE -->
        <script src="https://code.jquery.com/jquery-3.6.0.js" integrity="sha256-H+K7U5CnXl1h5ywQfKtSj8PCmoN9aaq30gDh27Xc0jk=" crossorigin="anonymous"></script>
        <script src="https://cdn.datatables.net/1.11.3/js/jquery.dataTables.min.js"></script>
        <script src="https://cdn.datatables.net/1.11.3/js/dataTables.bootstrap5.min.js"></script>
        <script src="JS/apptables.js" type="text/javascript"></script>
        
        <!--BIBLIOTECA PARA BOTONES DE EXPORTACION DE DATATABLES-->
        <script src="https://cdn.datatables.net/buttons/2.0.1/js/dataTables.buttons.min.js"></script>
        <script type="text/javascript" src="https://cdn.datatables.net/buttons/1.4.1/js/buttons.flash.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jszip/3.1.3/jszip.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/pdfmake/0.1.53/pdfmake.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/pdfmake/0.1.53/vfs_fonts.js"></script>
        <script src="https://cdn.datatables.net/buttons/2.0.1/js/buttons.html5.min.js"></script>
        <script src="https://cdn.datatables.net/buttons/2.0.1/js/buttons.print.min.js"></script>
        <script src="JS/app.js"></script>
        <script type="text/javascript">
            window.history.forward();
            function noBack() {
                window.history.forward();
            }
        </script>
        <script type="text/javascript">
                        function Actualizarganado(form) {
                            Swal.fire({
                                title: 'Estás seguro de actualizar este registro?',
                                text: "Al actualizar un registro no podrá recuperarlo!",
                                icon: 'info',
                                showCancelButton: true,
                                confirmButtonColor: '#3085d6',
                                cancelButtonColor: '#d33',
                                confirmButtonText: 'Actualizar cambios!',
                                cancelButtonText: 'Cancelar'
                              }).then((result) => {
                                if (result.isConfirmed) {
                                   form.submit();
                                }
                              });
                              return false;
                        } 
      </script>
        <%
            if(request.getSession().getAttribute("alertlogin")!=null)
            {
                if(request.getSession().getAttribute("alertlogin").equals("1")){
                    out.println("<script>Swal.fire({icon: 'success',title: 'Inicio de sesión exitoso!',showConfirmButton: false,timer: 1600})</script>");
                    request.getSession().setAttribute("alertlogin",null);
                }     
            }
            if (request.getSession().getAttribute("RespuestaAddUs") != null) {
                    if (request.getSession().getAttribute("RespuestaAddUs").equals("1")) {
                        out.println("<script>Swal.fire('Registro insertado correctamente!','Presione aceptar!','success')</script");
                        request.getSession().setAttribute("RespuestaAddUs", null);
                    } else {
                        out.println("<script>Swal.fire('Ocurrio un error al insertar el registro!','Presione aceptar!','error')</script");
                        request.getSession().setAttribute("RespuestaAddUs", null);
                    }
            }
            if (request.getSession().getAttribute("RespuestaPerfUs") != null) {
                    if (request.getSession().getAttribute("RespuestaPerfUs").equals("1")) {
                        out.println("<script>Swal.fire('Perfil actualizado correctamente!','Presione aceptar!','success')</script");
                        request.getSession().setAttribute("RespuestaPerfUs", null);
                    } else {
                        out.println("<script>Swal.fire('Ocurrio un error al actualizar el perfil!','Presione aceptar!','error')</script");
                        request.getSession().setAttribute("RespuestaPerfUs", null);
                    }
            }
        %>
        <div class="container-fluid p-0 m-0">
            <div class="row">
                <div class="col-md-4" id="sidb">
                    <div class="d-flex flex-column flex-shrink-0 text-white bg-dark vh-100 p-3 " id="myred" style="width: 100%; float: left; margin: auto; height: 100%;  transition: 0.5s;">
                        <a href="#" class="d-flex align-items-center mb-3 mb-md-0 me-md-auto text-white text-decoration-none">
                            <img src="img/logo.jpg" id="granj" alt="" width="150" height="150" class="rounded-circle me-2">
                        </a>
                        <span class="fs-4 txt" >Granja Don Alvaro</span>
                        <hr>
                        <ul class="nav nav-pills flex-column mb-auto" id="list">
                            <li title="Inicio">
                                <a href="Principal.jsp" class="nav-link text-white" id="ite">
                                    <span class="iconify" data-icon="mdi:greenhouse" style="font-size:135%;"></span>
                                    <label class="txt">Inicio</label>
                                </a>
                            </li>
                            
                            <li class="nav-item dropdown" title="Animales">
                                <a class="nav-link text-white dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" id="ite">
                                    <span class="iconify" data-icon="mdi:cow" style="font-size:135%;"></span>
                                    <label class="txt">Animales</label>
                                </a>
                                <ul class="dropdown-menu">
                                    <li><a class="dropdown-item" href="Controlador?accion=ListarGanado">&nbsp;<i class="fas fa-clipboard"></i>&nbsp;<label>Registro</label></a></li>
                                    <li><a class="dropdown-item" href="Gestacion.jsp"><span class="iconify" data-icon="healthicons:animal-cow" data-width="20" data-height="20"></span><label>Vacas cargadas</label></a></li>
                                    <li><a class="dropdown-item" href="GanadoEnfermedades.jsp"><span class="iconify" data-icon="healthicons:ppe-mask" data-width="20" data-height="20"></span><label>Enfermas</label></a></li>
                                    <li><a class="dropdown-item" href="DatosGenerales.jsp">&nbsp;<i class="fas fa-info"></i>&nbsp;&nbsp;<label>Datos generales</label></a></li>
                                </ul>
                            </li>
                            
                            <li title="Producción">
                                <a href="Produccion.jsp" class="nav-link text-white" id="ite">
                                    <span class="iconify" data-icon="mdi:beekeeper" style="font-size:135%;"></span>
                                    <label class="txt">Producción</label>
                                </a>
                            </li>
                            <li title="Notificaciones">
                                <a href="#" class="nav-link text-white" id="ite">
                                    <span class="iconify" data-icon="mdi:bell-outline" style="font-size:135%;"></span>
                                    <label class="txt">Notificaciones</label>
                                </a>
                            </li>
                            <li title="Calendario">
                                <a href="Controlador?accion=Eventos" class="nav-link text-white" id="ite">
                                    <span class="iconify" data-icon="bx:bx-calendar" style="font-size:135%;"></span>
                                    <label class="txt">Calendario</label>
                                </a>
                            </li>
                        </ul>
                        <hr>
                        <div class="dropdown" title="<%=request.getSession().getAttribute("Login")%>">
                            <a href="#" class="d-flex align-items-center text-white text-decoration-none dropdown-toggle"  id="dropdownUser1" data-bs-toggle="dropdown" aria-expanded="false">
                                <img src="https://www.clipartkey.com/mpngs/m/62-620518_clipart-abstract-user-icon-small-user-icon-png.png" alt="" width="32" height="32" class="rounded-circle me-2">
                                <strong class="txt"><%=request.getSession().getAttribute("Login")%></strong>
                            </a>
                            <ul class="dropdown-menu dropdown-menu-dark text-small shadow" aria-labelledby="dropdownUser1">
                                <%if(Integer.parseInt(request.getSession().getAttribute("Privilegio").toString())==1){ %>
                                <li><a class="dropdown-item" href="#" data-bs-toggle="modal" data-bs-target="#MdInsertarUsuario">Nuevo Usuario</a></li>
                                <li><a class="dropdown-item" href="Usuarios.jsp">Configuración</a></li>
                                <%}%>
                                <li><a class="dropdown-item" href="#" data-bs-toggle="modal" data-bs-target="#MdEditarUsuario">Perfil</a></li>
                                <li><hr class="dropdown-divider"></li>
                                <li><a class="dropdown-item" href="Controlador?accion=Salir">Cerrar sesión</a></li>
                            </ul>
                        </div>
                    </div>              
                </div>               
                <div class="col-md-8" style="overflow: scroll; height: 800px; width: 1155px;">
                    <table>
                        <tr>
                            <td>
                                <button style="border: none; background: #E7E9EB; font-size: 150%; " id="btnhambur"><i class="fas fa-bars" id="sidebar_btn"></i></button>
                            </td>
                            <td><div class="input-group rounded" style="width: 100% !important; transition: 0.5s; transition-property: color;">
                                    <input type="search" class="form-control rounded" placeholder="Buscar" aria-label="Search"
                                           aria-describedby="search-addon" />
                                    <button type="button" class="btn btn-dark">
                                        <i class="bi bi-search"></i>
                                    </button>
                                    <input type="hidden" id="UsPrivilegio" value="<%=request.getSession().getAttribute("Privilegio") %>">
                                </div></td>
                            <td>
                                <div>
                                    <a href="https://es-la.facebook.com/granjadonalvarosv/" style="text-decoration: none;" target="_blank"><i class="bi bi-facebook" style="font-size: 40px;"></i></a>
                                    <a href="https://www.instagram.com/granjadonalvarosv/?hl=es-la" style="text-decoration: none; "target="_blank"><i class="bi bi-instagram" style="font-size: 40px;"></i></a>
                                </div>
                            </td>
                        </tr>
                    </table>               
                    <div class="modal fade" id="MdInsertarUsuario" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
                        <div class="modal-dialog">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h5 class="modal-title" id="staticBackdropLabel">Agregar nuevo usuario</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                </div>
                                <div class="modal-body">
                                    <form action="Controlador" method="post">
                                        <div class="form-group">
                                            <label>Nombre:</label>
                                            <input type="text" class="form-control" name="txtNombre" aria-describedby="emailHelp" placeholder="Ingresar su Nombre" required>
                                        </div>
                                        <div class="form-group">
                                            <label>Login:</label>
                                            <input type="text" class="form-control" name="txtLogin" aria-describedby="emailHelp" placeholder="Ingresar su Login" required>
                                        </div>
                                        <div class="form-group">
                                            <label>Password:</label>
                                            <input type="password" class="form-control" name="txtPassword" aria-describedby="emailHelp" placeholder="Ingresar su contraseña" required>
                                        </div>
                                        <div class="form-group">
                                            <label>Email:</label>
                                            <input type="Email" class="form-control" name="txtEmail" aria-describedby="emailHelp" placeholder="Ingresar su Correo" required>
                                        </div>
                                        <div class="form-group">
                                            <label>Privilegio:</label>
                                            <select name="cboPrivilegio" id="listPrivilegios" class="form-control" required>
                                                <option>Seleccionar Privilegio</option>
                                                
                                            </select>
                                        </div>
                                        
                                        <div class="form-group">
                                            <label>Estado:</label>
                                            <div class="form-check">
                                                <label>Activo</label><input type="checkbox" name="chkEstado" value="true" class="form-check-input" >
                                            </div>
                                        </div>

                                        <div class="modal-footer">
                                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                            <button type="submit" class="btn btn-primary" value="InsertarUsuario" name="accion">Guardar cambios</button>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                    <!--Mi perfil -->
                    <div class="modal fade" id="MdEditarUsuario" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
                        <div class="modal-dialog">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h5 class="modal-title" id="staticBackdropLabel">Mi perfil</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                </div>
                                <div class="modal-body">
                                    <form action="Controlador" method="post" onsubmit="return confirm('Desea guardar los cambios?');">
                                        <div class="form-group">
                                            <label>Nombre:</label>
                                            <input type="hidden" class="form-control" value="<%=request.getSession().getAttribute("IdCodigo")%>" name="txtIdUs" aria-describedby="emailHelp" placeholder="Ingresar su Nombre" required>
                                            <input type="text" class="form-control" value="<%=request.getSession().getAttribute("Nombre")%>" name="txtNombre" aria-describedby="emailHelp" placeholder="Ingresar su Nombre" required>
                                        </div>
                                        <div class="form-group">
                                            <label>Login:</label>
                                            <input type="text" class="form-control" value="<%=request.getSession().getAttribute("Login")%>" name="txtLogin" aria-describedby="emailHelp" placeholder="Ingresar su Login" required>
                                        </div>
                                        <div class="form-group">
                                            <label>Password:</label>
                                            <input type="password" class="form-control" value="<%=request.getSession().getAttribute("contra")%>" name="txtPassword" aria-describedby="emailHelp" placeholder="Ingresar su contraseña" required>
                                        </div>
                                        <div class="form-group">
                                            <label>Email:</label>
                                            <input type="Email" class="form-control" value="<%=request.getSession().getAttribute("Email")%>" name="txtEmail" aria-describedby="emailHelp" placeholder="Ingresar su Correo" required>
                                        </div>

                                        <div class="modal-footer">
                                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                            <button type="submit" class="btn btn-primary" value="EditarPerfil" name="accion">Guardar cambios</button>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>





