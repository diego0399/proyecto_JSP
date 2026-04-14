<%-- 
    Document   : Ganado
    Created on : 10-18-2021, 05:23:42 PM
    Author     : PC
--%>

<%@page import="Modelo.Animal"%>
<%@page import="java.util.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/encabezado.jsp" %>
<% if(request.getSession().getAttribute("RespuestaAddGanado")!=null){
      if(request.getSession().getAttribute("RespuestaAddGanado").equals("1"))
      {
          out.println("<script>Swal.fire('Registro insertado correctamente!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("RespuestaAddGanado",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al insertar el registro!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("RespuestaAddGanado",null);   
      }
   }
   if (request.getSession().getAttribute("RespuestaDelGanado") != null) {
      if (request.getSession().getAttribute("RespuestaDelGanado").equals("1")) {
           out.println("<script>Swal.fire('Registro eliminado correctamente!','Presione aceptar!','success')</script");
           request.getSession().setAttribute("RespuestaDelGanado", null);
       } else {
           out.println("<script>Swal.fire('Ocurrio un error al eliminar el registro!','Presione aceptar!','error')</script");
           request.getSession().setAttribute("RespuestaDelGanado", null);
       }
    }
   if (request.getSession().getAttribute("RespuestaEditGanado") != null) {
      if (request.getSession().getAttribute("RespuestaEditGanado").equals("1")) {
           out.println("<script>Swal.fire('Registro actualizado correctamente!','Presione aceptar!','success')</script");
           request.getSession().setAttribute("RespuestaEditGanado", null);
       } else {
           out.println("<script>Swal.fire('Ocurrio un error al actualizar el registro!','Presione aceptar!','error')</script");
           request.getSession().setAttribute("RespuestaEditGanado", null);
       }
    }   
%>  
                    <h1 style="font-size: 400%; text-align: center;">GANADO <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#MdInsertar"><i class="far fa-plus-square"></i> Agregar</button></h1>
                    <br>
                    <table class="table" id="gana"  style="width:100%;">
                        <thead>
                            <tr>
                                <th scope="col">#Codigo</th>
                                <th scope="col">Sexo</th>
                                <th scope="col">Fechanacimiento</th>
                                <th scope="col">Madre</th>
                                <th scope="col">Tipo</th>
                                <th scope="col">Alimentación</th>
                                <th scope="col">Salud</th>
                                <th scope="col">Producción</th>
                                <th scope="col">Cantidaproducida</th>
                                <th scope="col">Gestación</th>
                                <th scope="col">Usuario</th>
                                <th scope="col">Acciones</th>
                                <th></th>
                            </tr>
                        </thead>
                        <tbody>

                        </tbody>
                    </table>

                    <!-- Modal Insertar-->
                    <% 
                       List<Animal> datosmadre= (ArrayList)request.getSession().getAttribute("ListadoMadres");
                       List<Animal> datoscomida= (ArrayList)request.getSession().getAttribute("ListadoComida");
                       List<Animal> datoscategoria= (ArrayList) request.getSession().getAttribute("ListadoCategoria");
                    %>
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
                                            <label>Código</label>
                                            <input type="text" class="form-control" name="txtCodigo" aria-describedby="emailHelp" required placeholder="Ingresar codigo">
                                        </div>
                                        <div class="form-group">
                                            <label>Sexo</label>
                                            <select name="cboSexo" class="form-control" required>
                                                <option>Seleccionar sexo</option>
                                                <option value="Macho">Macho</option>
                                                <option value="Hembra">Hembra</option>
                                            </select>
                                        </div> 
                                        <div class="form-group">
                                            <label>Fecha nacimiento:</label>
                                            <input required type="date" name="txtFechanacimiento" class="form-control">
                                        </div>
                                        <div class="form-group">
                                            <label>Etapa:</label>
                                            <select name="cboCategoria" class="form-control" required>
                                                <option>Seleccionar etapa</option>
                                                
                                                <%
                                                    for(Animal rs_listadocategoria:datoscategoria) {
                                                        out.println("<option value='" + rs_listadocategoria.getIdCat() + "'>" + rs_listadocategoria.getNombreCat() + "</option>");

                                                    }
                                                %>
                                            </select>
                                        </div> 
                                        <div class="form-group">
                                            <label>Madre:</label>
                                            <select name="cboMadre" class="form-control" required>
                                                <option>Seleccionar madre</option>
                                                <option value="0">Ninguna</option>
                                                <% for (Animal rs_listadomadres:datosmadre) {
                                                        out.println("<option value='" + rs_listadomadres.getCodMadre() + "'>" + rs_listadomadres.getCodMadre() + "</option>");
                                                    }
                                                %>
                                            </select>
                                        </div> 

                                        <div class="form-group">
                                            <label>Estado:</label>
                                            <select name="cboEstado" id="cboEst" class="form-control" required>
                                                <option>Seleccionar el estado</option>
                                                <option value="1">Produciendo</option>
                                                <option value="2">Horra</option>
                                                <option value="3">No produce</option>
                                            </select>
                                        </div>
                                        <div class="form-group prod" style="display: none;">
                                            <label>Cantidad de produccion (Litros)</label>
                                            <input type="text" class="form-control" name="txtCantidad" aria-describedby="emailHelp" placeholder="Ingresar cantidad">
                                        </div>                                       
                                        <div class="form-group">
                                            <label>Alimentación:</label>
                                            <select name="cboAlimentacion" class="form-control"required>
                                                <option>Seleccionar alimentación</option>
                                                <% for (Animal rs_listadocomida:datoscomida) {
                                                        out.println("<option value='" + rs_listadocomida.getIdcomida() + "'>" + rs_listadocomida.getDescripcionComida() + "</option>");
                                                    }
                                                %>
                                            </select>
                                        </div> 
                                        <div class="form-group">
                                            <label>Salud:</label>
                                            <div class="form-check">
                                                <label>Sana</label><input type="checkbox" name="chkSalud" value="true" class="form-check-input" >
                                            </div>
                                        </div>

                                        <div class="modal-footer">
                                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                            <button type="submit" class="btn btn-primary" value="InsertarGanado" name="accion">Guardar cambios</button>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                     <!-- Modal Editar-->
                     <% 
                       List<Animal> datosmadre2= (ArrayList)request.getSession().getAttribute("ListadoMadres2");
                       List<Animal> datoscomida2= (ArrayList)request.getSession().getAttribute("ListadoComida2");
                       List<Animal> datoscategoria2= (ArrayList)request.getSession().getAttribute("ListadoCategoria2");
                    %>
                    <div class="modal fade" id="MdEditar" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
                        <div class="modal-dialog">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h5 class="modal-title" id="staticBackdropLabel">Editar registro</h5>
                                    <button type="button" class="btn-close" id="btnCerrarfrmEd" data-bs-dismiss="modal" aria-label="Close"></button>
                                </div>
                                <div class="modal-body">
                                    <form action="Controlador" id="frmEditarG" method="post" onsubmit="return confirm('Desea guardar los cambios?');">
                                        <div class="form-group">
                                            <label>Código</label>
                                            <input type="text" class="form-control" id="txtCo" name="txtCodigo" aria-describedby="emailHelp" placeholder="Ingresar codigo">
                                            <input type="hidden" class="form-control" name="txtCodigoold" id="txtIdganado" aria-describedby="emailHelp" >
                                        </div>
                                        <div class="form-group">
                                            <label>Sexo</label>
                                            <select name="cboSexo" id="cboSex" class="form-control">
                                                <option value="Macho">Macho</option>
                                                <option value="Hembra">Hembra</option>
                                            </select>
                                        </div> 
                                        <div class="form-group">
                                            <label>Fecha nacimiento:</label>
                                            <input type="date" name="txtFechanacimiento" id="txtFech" class="form-control">
                                        </div>

                                        <div class="form-group">
                                            <label>Etapa:</label>
                                            <select name="cboCategoria" id="cboCat" class="form-control">  
                                                <%
                                                    for (Animal rs_listadocategoria2:datoscategoria2) {
                                                        out.println("<option value='" + rs_listadocategoria2.getIdCat() + "'>" + rs_listadocategoria2.getNombreCat() + "</option>");

                                                    }
                                                %>
                                            </select>
                                        </div> 

                                        <div class="form-group">
                                            <label>Madre:</label>
                                            <select name="cboMadre" id="cboMadr" class="form-control" disabled>
                                                <option value="0">Ninguna</option>
                                                <%for (Animal rs_listadomadres2:datosmadre2) {
                                                        out.println("<option value='" + rs_listadomadres2.getCodMadre() + "'>" + rs_listadomadres2.getCodMadre() + "</option>");
                                                    }
                                                %>
                                            </select>
                                        </div> 

                                        <div class="form-group">
                                            <label>Estado:</label>
                                            <select name="cboEstado" id="cboEstup" class="form-control">
                                                <option value="1">Produciendo</option>
                                                <option value="2">Horra</option>
                                                <option value="3">No produce</option>
                                            </select>
                                        </div>
                                        <div class="form-group produp">
                                            <label>Cantidad de produccion (Litros)</label>
                                            <input type="text" class="form-control" name="txtCantidad" id="cantidprod" aria-describedby="emailHelp" placeholder="Ingresar cantidad">
                                        </div> 
                                        <div class="form-group">
                                            <label>Alimentación:</label>
                                            <select name="cboAlimentacion" id="cboAlim" class="form-control">
                                                <%for (Animal rs_listadocomida2:datoscomida2) {
                                                        out.println("<option value='" + rs_listadocomida2.getIdcomida() + "'>" + rs_listadocomida2.getDescripcionComida() + "</option>");
                                                    }
                                                %>
                                            </select>
                                        </div> 
                                        <div class="form-group">
                                            <label>Salud:</label>
                                            <div class="form-check">
                                                <label>Sana</label><input type="checkbox" name="chkSalud" id="chkSa" value="true" class="form-check-input" >
                                            </div>
                                        </div>
                                        <div class="modal-footer">
                                            <button type="button" id="btnCerrarfrmEd" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                            <button type="submit" id="btnupGanado" class="btn btn-primary" value="EditarGanado" name="accion">Guardar cambios</button>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>              
                 </div>
            </div>
        </div>
     </body>
</html>