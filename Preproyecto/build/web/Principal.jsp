<%-- 
    Document   : Principal
    Created on : 10-04-2021, 09:02:47 PM
    Author     : PC
--%>

<%@page import="Modelo.Persona"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/encabezado.jsp" %>
                  
<br><br>
                    <div id="carouselExampleIndicators" class="carousel slide" data-bs-ride="carousel">
                        <div class="carousel-indicators">
                            <button type="button" data-bs-target="#carouselExampleIndicators" data-bs-slide-to="0" class="active" aria-current="true" aria-label="Slide 1"></button>
                            <button type="button" data-bs-target="#carouselExampleIndicators" data-bs-slide-to="1" aria-label="Slide 2"></button>
                            <button type="button" data-bs-target="#carouselExampleIndicators" data-bs-slide-to="2" aria-label="Slide 3"></button>
                        </div>
                        <div class="carousel-inner">
                            <div class="carousel-item active">
                                <img src="CSS/imagenes/imagen1.jpg" width="200" height="600" class="d-block w-100" alt="...">
                            </div>
                            <div class="carousel-item">
                                <img src="CSS/imagenes/imagen2.jpg" width="200" height="600" class="d-block w-100" alt="...">
                            </div>
                            <div class="carousel-item">
                                <img src="CSS/imagenes/imagen3.jpg" width="200" height="600" class="d-block w-100" alt="...">
                            </div>
                        </div>
                        <button class="carousel-control-prev" type="button" data-bs-target="#carouselExampleIndicators" data-bs-slide="prev">
                            <span class="carousel-control-prev-icon" aria-hidden="true"></span>
                            <span class="visually-hidden">Previous</span>
                        </button>
                        <button class="carousel-control-next" type="button" data-bs-target="#carouselExampleIndicators" data-bs-slide="next">
                            <span class="carousel-control-next-icon" aria-hidden="true"></span>
                            <span class="visually-hidden">Next</span>
                        </button>
                    </div>
<br>
                    <table style="width: 90%;">
                        <tr>
                            <td><div class="card text-white bg-primary mb-3" style="max-width: 18rem; ">
                                    <div class="card-header">Total animales</div>
                                    <div class="card-body" >
                                        <h5 class="card-title"><%=request.getSession().getAttribute("TotalAnimales")%></h5>
                                        <p class="card-text"><img src="img/iconcow.png" width="250" height="150"></p>
                                    </div>
                                </div></td>

                            <td>
                                <div class="card text-dark bg-warning mb-3" style="max-width: 18rem; color: white;">
                                    <div class="card-header">Capacidad de carga</div>
                                    <div class="card-body">
                                        <h5 class="card-title"><%=request.getSession().getAttribute("TotalAnimales")%>/50</h5>
                                        <p class="card-text" style="text-align: center;"><img src="img/iconfarm.png" width="150" height="150"></p>
                                    </div>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div class="card text-white bg-danger mb-3" style="max-width: 18rem;">
                                    <div class="card-header">Vacas fallecidas</div>
                                    <div class="card-body">
                                        <h5 class="card-title"><%=request.getSession().getAttribute("Fallecidas")%></h5>
                                        <p class="card-text" style="text-align: center;"><img src="img/iconrip.png" width="130" height="150"></p>
                                    </div>
                                </div>
                            </td>
                            <td>
                                <div class="card text-white bg-success mb-3" style="max-width: 18rem;">
                                    <div class="card-header">Vacas en cuarentena</div>
                                    <div class="card-body">
                                        <h5 class="card-title"><%=request.getSession().getAttribute("Enfermas")%></h5>
                                        <p class="card-text" style="text-align: center;"><img src="img/iconcowquarantine.png" width="130" height="150"></p>
                                    </div>
                                </div>
                            </td>
                        </tr>
                    </table>
                 </div> <!-- cierre columna -->
            </div>  <!-- cierre de fila -->   
        </div> <!-- cierre de conteiner -->
    </body>
</html>
