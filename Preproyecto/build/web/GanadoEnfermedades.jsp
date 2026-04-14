<%-- 
    Document   : GanadoEnfermedades
    Created on : 11-13-2021, 06:33:20 PM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/encabezado.jsp" %>
<% 
   if(request.getSession().getAttribute("RespuestaEditProdu")!=null){
      if(request.getSession().getAttribute("RespuestaEditProdu").equals("1"))
      {
          out.println("<script>Swal.fire('Registro modificado!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("RespuestaEditProdu",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al modificar el registro!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("RespuestaEditProdu",null);   
      }
   }
   if(request.getSession().getAttribute("RespuestaCuraGan")!=null){
      if(request.getSession().getAttribute("RespuestaCuraGan").equals("1"))
      {
          out.println("<script>Swal.fire('La vacuna fue aplicada con exito!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("RespuestaCuraGan",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al aplicar la vacuna!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("RespuestaCuraGan",null);   
      }
   }
%>

            <h1 style="font-size: 400%; text-align: center;">GANADO ENFERMO
                <img src="img/cowsick.png" id="granj" alt="" width="150" height="150" class="rounded-circle me-2">
            </h1>
                    <table class="table" id="gansick">
                        <thead>
                            <tr>
                                <th scope="col">ID</th>
                                <th scope="col">Vaca</th>
                                <th scope="col">Descripción</th>
                                <th scope="col">Acciones</th>    
                            </tr>
                        </thead>
                        <tbody>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>       
        <div class="modal fade" id="MdEditarProd" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="staticBackdropLabel">Editar registro</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador" method="post" onsubmit="return confirm('Desea guardar los cambios?');">
                            <div class="form-group">
                                <label>Cantidad de produccion (Litros)</label>
                                <input type="text" class="form-control" name="txtCantidadpr" id="txtCantidadpro" aria-describedby="emailHelp" placeholder="Ingresar cantidad producida">
                                <input type="hidden" class="form-control" name="txtIdprod" id="txtIdprodu" aria-describedby="emailHelp" placeholder="Ingresar cantidad producida">
                            </div>

                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                <button type="submit" class="btn btn-primary" value="EditarProduccion" name="accion">Guardar cambios</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div> 
    </body>
</html>               