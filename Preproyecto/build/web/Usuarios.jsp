<%-- 
    Document   : Usuarios
    Created on : 11-07-2021, 10:35:06 AM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/encabezado.jsp" %>
<% 
    if(request.getSession().getAttribute("Privilegio")!=null){
      if(request.getSession().getAttribute("Privilegio").equals("2"))
      {
          request.getRequestDispatcher("Principal.jsp").forward(request, response);
      }
   }
    
   if(request.getSession().getAttribute("RespuestaEditUs")!=null){
      if(request.getSession().getAttribute("RespuestaEditUs").equals("1"))
      {
          out.println("<script>Swal.fire('Registro modificado!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("RespuestaEditUs",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al modificar el registro!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("RespuestaEditUs",null);   
      }
   }
   if (request.getSession().getAttribute("RespuestaDelUs") != null) {
      if (request.getSession().getAttribute("RespuestaDelUs").equals("1")) {
           out.println("<script>Swal.fire('Registro eliminado correctamente!','Presione aceptar!','success')</script");
           request.getSession().setAttribute("RespuestaDelUs", null);
       } else {
           out.println("<script>Swal.fire('Ocurrio un error al eliminar el registro!','Presione aceptar!','error')</script");
           request.getSession().setAttribute("RespuestaDelUs", null);
       }
    }
%>
            <h1 style="font-size: 400%; text-align: center;">USUARIOS <img src="img/usuarios.png" id="granj" alt="" width="230" height="130" class="rounded-circle me-2">
            </h1>
                    <table class="table" id="listausuarios">
                        <thead>
                            <tr>
                                <th scope="col">ID</th>
                                <th scope="col">Nombre</th>
                                <th scope="col">Login</th>
                                <th scope="col">Password</th>
                                <th scope="col">Email</th>    
                                <th scope="col">Estado</th>   
                                <th scope="col">Privilegio</th>
                                <th scope="col">Fecha</th>
                                <th scope="col">Acciones</th> 
                            </tr>
                        </thead>
                        <tbody>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>       
        <div class="modal fade" id="MdEditarUs" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="staticBackdropLabel">Editar usuario</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador" method="post" onsubmit="return confirm('Desea guardar los cambios?');">
                            <div class="form-group">
                                <label>Nombre:</label>
                                <input type="text" class="form-control" name="txtNombre" id="txtNombreUs" aria-describedby="emailHelp" required placeholder="Ingrese su nombre:" required>
                                <input type="hidden" class="form-control" name="txtIdUs" id="txtIDUsuario" aria-describedby="emailHelp" placeholder="Ingresar Id de Usuario:" required>
                            </div>
                            <div class="form-group">
                                <label>Login:</label>
                                <input type="text" class="form-control" name="txtLogin" id="txtLoginus" aria-describedby="emailHelp" placeholder="Ingrese su login:" required>
                            </div>
                            <div class="form-group">
                                <label>Password:</label>
                                <input type="password" class="form-control" name="txtPassword" id="txtPass" aria-describedby="emailHelp" placeholder="Ingresar su contraseña" required>
                            </div>
                            <div class="form-group">
                                <label>Email:</label>
                                <input type="text" class="form-control" name="txtEmail" pattern="^[a-zA-Z0-9.!#$%&’*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(?:\.[a-zA-Z0-9-]+)*$" title="Debe escribir un email correcto" id="txtEmailus" aria-describedby="emailHelp" placeholder="Ingrese su email:" required >
                            </div>
                             <div class="form-group">
                                <label>Privilegio:</label>
                                <select name="cboPrivilegio" id="listPrivilegiosEdit" class="form-control">
                                    
                                </select>
                            </div>
                            
                            <div class="form-group">
                                <label>Estado:</label>
                                <div class="form-check">
                                    <label>Activo</label><input type="checkbox" name="chkEstado" id="chkEstadous" value="true" class="form-check-input" >
                                </div>
                            </div>

                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                <button type="submit" class="btn btn-primary" value="Actualizarusuario" name="accion">Guardar cambios</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div> 
    </body>
</html>               
