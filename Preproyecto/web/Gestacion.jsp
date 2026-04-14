<%-- 
    Document   : Gestacion
    Created on : 11-15-2021, 12:16:53 AM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/encabezado.jsp" %>
<% 
    if(request.getSession().getAttribute("RespuestaAddGest")!=null){
      if(request.getSession().getAttribute("RespuestaAddGest").equals("1"))
      {
          out.println("<script>Swal.fire('Registro insertado correctamente!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("RespuestaAddGest",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al insertar el registro!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("RespuestaAddGest",null);   
      }
   }
     
   if(request.getSession().getAttribute("RespuestaEstadoGest")!=null){
      if(request.getSession().getAttribute("RespuestaEstadoGest").equals("1"))
      {
          out.println("<script>Swal.fire('El estado fue actualizado!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("RespuestaEstadoGest",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al actualizar el estado!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("RespuestaEstadoGest",null);   
      }
   }
   if (request.getSession().getAttribute("RespuestaDelGest") != null) {
      if (request.getSession().getAttribute("RespuestaDelGest").equals("1")) {
           out.println("<script>Swal.fire('Registro eliminado correctamente!','Presione aceptar!','success')</script");
           request.getSession().setAttribute("RespuestaDelGest", null);
       } else {
           out.println("<script>Swal.fire('Ocurrio un error al eliminar el registro!','Presione aceptar!','error')</script");
           request.getSession().setAttribute("RespuestaDelGest", null);
       }
    }
%>

            <h1 style="font-size: 400%; text-align: center;">GESTACION <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#MdInsertar"><i class="far fa-plus-square"></i> Agregar</button>
                <img src="img/vacages.png" id="granj" alt="" width="150" height="150" class="rounded-circle me-2">
            </h1>
                    <table class="table" id="gestacion">
                        <thead>
                            <tr>
                                <th scope="col">Vaca</th>
                                <th scope="col">id</th>
                                <th scope="col">Descripcion</th>
                                <th scope="col">Tiempo Fertil</th>
                                <th scope="col">Embarazos</th>
                                <th scope="col">Estado de Embarazo</th>
                                <th scope="col">Acciones</th> 
                                <th></th>
                            </tr>
                        </thead>
                        <tbody>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>  
        <!--Insertar-->
        <div class="modal fade" id="MdInsertar" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="staticBackdropLabel">Agregar nuevo registro</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador" method="post">
                            <div class="form-group">
                                <label>Vaca:</label>
                                <select name="cboVaca" id="listVacas" class="form-control" required>
                                    <option>Seleccionar Vaca</option>
                                </select>
                            </div>
                            <div class="form-group">
                                <label>TiempoFertil:</label>
                                <input type="text" class="form-control" name="txtTiempo" aria-describedby="emailHelp" required placeholder="Ingresar Tiempo">
                            </div>
                            <div class="form-group">
                                <label>Fecha de inicio:</label>
                                <input type="date" class="form-control" name="txtFecha" aria-describedby="emailHelp" required >
                            </div>

                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                <button type="submit" class="btn btn-primary" value="InsertarControlGestacion" name="accion">Guardar cambios</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
        
        
        <!--Editar -->
        <div class="modal fade" id="MdEditarEstado" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="staticBackdropLabel">Editar registro</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador" method="post" onsubmit="return confirm('Desea guardar los cambios?');">
                            
                            <div class="form-group">
                                <input type="hidden" class="form-control" name="txtIdges" id="txtIdgest" aria-describedby="emailHelp" placeholder="Ingresar cantidad producida">
                                <label>Estado Embarazo:</label>
                                <div class="form-check">
                                    <label>Estable</label><input type="checkbox" id="chkEstadoges" name="chkEstado" value="true" class="form-check-input" >
                                </div>
                            </div>
                            

                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                <button type="submit" class="btn btn-primary" value="EditarEstadoEmbarazo" name="accion">Guardar cambios</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div> 
    </body>
</html>               
