<%-- 
    Document   : Calendario
    Created on : 10-18-2021, 07:49:42 PM
    Author     : PC
--%>

<%@page import="java.util.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/encabezado.jsp" %>
<%
    out.println("<script src='JS/moment.min.js' type='text/javascript'></script>");
    //<!-- Full Calendar-->
    out.println("<script src='JS/fullcalendar.min.js' type='text/javascript'></script>");
    out.println("<link href='CSS/fullcalendar.min.css' rel='stylesheet' type='text/css'/>");
    out.println("<script src='JS/es.js' type='text/javascript'></script>");
    //Clockpicker
    out.println("<script src='JS/bootstrap-clockpicker.js' type='text/javascript'></script>");
    out.println("<link href='CSS/bootstrap-clockpicker.css' rel='stylesheet' type='text/css'/>");
    
    List<Persona> datosEventos = (ArrayList) request.getSession().getAttribute("ListaEventos");
    if(request.getSession().getAttribute("EventoInser")!=null){
      if(request.getSession().getAttribute("EventoInser").equals("1"))
      {
          out.println("<script>Swal.fire('Evento agregado correctamente!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("EventoInser",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al agregar el evento!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("EventoInser",null);   
      }
   }
    if(request.getSession().getAttribute("EventoEdit")!=null){
      if(request.getSession().getAttribute("EventoEdit").equals("1"))
      {
          out.println("<script>Swal.fire('Evento actualizado correctamente!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("EventoEdit",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al actualizar el evento!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("EventoEdit",null);   
      }
   }
    if(request.getSession().getAttribute("EventoDel")!=null){
      if(request.getSession().getAttribute("EventoDel").equals("1"))
      {
          out.println("<script>Swal.fire('Evento eliminado correctamente!','Presione aceptar!','success')</script");
          request.getSession().setAttribute("EventoDel",null);
      }
      else{
          out.println("<script>Swal.fire('Ocurrio un error al eliminar el evento!','Presione aceptar!','error')</script");
          request.getSession().setAttribute("EventoDel",null);   
      }
   }
%>
<br>          
                    <div class="container">
                        <div class="row">
                            <div class="col"></div>
                            <div class="col-7"><div id="CalendarioWeb"></div></div>
                            <div class="col"></div>
                        </div>
                    </div>
         
                 </div>
            </div>
        </div>      
        <!--Modal(Agregar,Modifcar,Eliminar --->
        <div class="modal fade" id="MdCalendarioEventos" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="tituloEvento"></h5>
                        <button type="button" id="btnCloseCalendar" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">   
                        <form action="Controlador" id="frmEventos" method="POST">
                            <input type="hidden" id="txtID" class="form-control"  name="txtID" readonly>
                            <label>Fecha:</label>
                            <input type="date" class="form-control" name="txtFecha" id="txtFecha" aria-describedby="emailHelp" required placeholder="Ingresar fecha">
                            <div id="fechp">
                                <label>Fecha aproximada de parto:</label>
                                <input type="date" class="form-control" name="txtFecha" id="txtFechaaprox" aria-describedby="emailHelp" required readonly>
                            </div>
                            <label>Título:</label>
                            <input type="text" class="form-control" name="txtTitulo" id="txtTitulo" aria-describedby="emailHelp" required placeholder="Ingresar título">
                            <label>Hora:</label>
                            <div class="input-group clockpicker" data-autoclose="true">
                                <input type="text" class="form-control" name="txtHora" id="txtHora"  aria-describedby="emailHelp" required readonly>
                            </div>
                            <label>Descripcion:</label>
                            <textarea class="form-control" rows="3" name="txtDescripcion" id="txtDescripcion" aria-describedby="emailHelp" required placeholder="Ingresar descripción"></textarea>
                            <div id="registeventforus">
                                <label>Registrado por:</label>
                                <input type="text" class="form-control" name="txtUserevent" id="txtUserevent" aria-describedby="emailHelp" required readonly>
                            </div>
                            <label>Color:</label>
                            <input type="color" class="form-control" value="#FF0000" name="txtColor" id="txtColor" aria-describedby="emailHelp" required>
                            <label>Color de Texto:</label>
                            <input type="color" class="form-control" value="#FFFFFF" name="txtTexColor" id="txtTexColor" aria-describedby="emailHelp" required>
                            <div class="modal-footer">
                                <button type="submit" name="accion" value="AgregarEventos" id="btnAgregar" class="btn btn-success">Agregar</button>
                                <button type="submit" name="accion" value="EditarEventos" id="btnModificar" class="btn btn-primary btnEditarEv">Modificar</button>
                                <button type="submit" name="accion" id="btnBorrar" class="btn btn-danger btnBorrarEv">Borrar</button>
                                <button type="button" id="btnCloseCalendar1" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
        <script>
            $(document).ready(function () {
                $('#CalendarioWeb').fullCalendar({
                    header: {
                        left: 'today,prev,next',
                        center: 'title',
                        right: 'month,basicWeek,basicDay,agendaWeek,agendaDay'

                    },

                    dayClick: function (date, jsEvent, view) {   //Funcion al dar clic en un día
                        $('#tituloEvento').html("Agregar nuevo evento");
                        $('#fechp').hide();
                        $('#registeventforus').hide();
                        $('#txtFecha').val(date.format());
                        $('#txtHora').val("10:30");
                        $('#btnAgregar').show();
                        $('#btnModificar').hide();
                        $('#btnBorrar').hide();
                        $("#MdCalendarioEventos").modal('show');         
                    },
                   events: [
                                    <% for(Persona Eventos:datosEventos){
                                    %>
                                          {
                                            id: "<%=Eventos.getIdEvento()%>",
                                            title: "<%=Eventos.getTitle()%>", 
                                            descripcion : "<%=Eventos.getDescripcion()%>", 
                                            start : "<%=Eventos.getStart()%>", 
                                            end : "<%=Eventos.getEnd()%>", 
                                            color : "<%=Eventos.getColor()%>", 
                                            textColor : "<%=Eventos.getTextColor()%>",
                                            user: "<%=Eventos.getLogin() %>"
                                           },
                                    <%}%>
                            ],

                    eventClick: function (calEvent, jsEvent, view) {
                        $('#tituloEvento').html(calEvent.title);
                        var titulo=$('#tituloEvento').html();
           
                        if(titulo==='Gestacion')
                        {
                            var FechaFin=calEvent.end._i.split(" ");
                            $('#fechp').show();
                            $('#txtFechaaprox').val(FechaFin[0]);
                        }
                        else
                        {
                            $('#fechp').hide();
                        }
                        //Mostrar la información del evento en los inputs
                        $('#registeventforus').show();
                        $('#txtDescripcion').val(calEvent.descripcion);
                        $('#txtID').val(calEvent.id);
                        $('#txtTitulo').val(calEvent.title);
                        $('#txtColor').val(calEvent.color);
                        $('#txtTexColor').val(calEvent.textColor);
                        FechaHora= calEvent.start._i.split(" ");
                        $('#txtFecha').val(FechaHora[0]);
                        $('#txtHora').val(FechaHora[1]);
                        $('#txtUserevent').val(calEvent.user);
                        $('#btnAgregar').hide();
                        $('#btnModificar').show();
                        $('#btnBorrar').show();
                        $("#MdCalendarioEventos").modal('show'); 
                    }
                });
                //Al cerrar el formulario limpia los contenedores
                $("#btnCloseCalendar").click(function (date) {
                    $('#tituloEvento').html("Agregar nuevo evento");
                    $('#txtDescripcion').val("");
                    $('#txtID').val("");
                    $('#txtTitulo').val("");
                    $('#txtColor').val('#FF0000');
                    $('#txtTexColor').val("#FFFFFF");
                    $('#txtHora').val("10:30");
                    $('#txtFecha').val(date.format());      
                });
                $("#btnCloseCalendar1").click(function (date) {
                    $('#tituloEvento').html("Agregar nuevo evento");
                    $('#txtDescripcion').val("");
                    $('#txtID').val("");
                    $('#txtTitulo').val("");
                    $('#txtColor').val('#FF0000');
                    $('#txtTexColor').val("#FFFFFF");
                    $('#txtHora').val("10:30");
                    $('#txtFecha').val(date.format());         
                });
                //Pregunta si se desea eliminar el evento
                $(document).on("click", ".btnBorrarEv", function (e) {
                    e.preventDefault();
                    ID=$('#txtID').val(); //capturo el ID
                    evento=$('#txtTitulo').val();

                    Swal.fire({
                        title: 'Estás seguro de eliminar este evento ' + evento + '?',
                        text: "Al eliminar un registro no podrá recuperarlo!",
                        icon: 'warning',
                        showCancelButton: true,
                        confirmButtonColor: '#3085d6',
                        cancelButtonColor: '#d33',
                        confirmButtonText: 'Eliminar!',
                        cancelButtonText: 'Cancelar'
                    }).then((result) => {
                        if (result.isConfirmed) {
                            window.location.href = "Controlador?accion=EliminarEventos&ID=" + ID + "";
                        }
                    });
                });   
            });        
            $('.clockpicker').clockpicker();
        </script>  
     </body>
</html>
