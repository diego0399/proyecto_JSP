package Controlador;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Modelo.Persona;
import Modelo.Animal;
import Modelo.Granja;
import Modelo.Exception_Exception;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import static java.lang.System.out;
import java.sql.ResultSet;
import java.util.*;
import javax.xml.ws.WebServiceRef;
import Modelo.WsDatos_Service;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet(name = "Controlador", urlPatterns = {"/Controlador"})
public class Controlador extends HttpServlet {
    @WebServiceRef(wsdlLocation = "WEB-INF/wsdl/localhost_8080/wsData/wsDatos.wsdl")
    private WsDatos_Service service;
   
    Persona p;
    Animal a;
    ResultSet rs;

    int r = 0;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, Exception_Exception {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String accion = request.getParameter("accion");
        Modelo.WsDatos dao = service.getWsDatosPort();
       
        rs = null;
        switch (accion) {
            case "Ingresar":
                p=new Persona();
                if (request.getParameter("txtLogin").isEmpty() || request.getParameter("txtPassword").isEmpty()) {
                    request.getSession().setAttribute("persona", p);
                    request.getSession().setAttribute("Logueado", null);//Indica sesión cerrada
                    request.getRequestDispatcher("index.jsp").forward(request, response);
                    return;
                }  
                p.setLogin(request.getParameter("txtLogin"));
                p.setPassword(request.getParameter("txtPassword"));
                p=dao.validarAcceso(p.getLogin(),p.getPassword());//Ejecuta el proceso en la base de datos
                request.getSession().setAttribute("persona", p);
                if (p.getIdUsuario() > 0) {
                    request.getSession().setAttribute("Logueado", "1");
                    request.getSession().setAttribute("alertlogin", "1");
                    request.getSession().setAttribute("IdCodigo", p.getIdUsuario());
                    request.getSession().setAttribute("Nombre", p.getNombre());
                    request.getSession().setAttribute("Login", p.getLogin());
                    request.getSession().setAttribute("contra", p.getPassword());
                    request.getSession().setAttribute("Privilegio", p.getIdPrivilegio());
                    request.getSession().setAttribute("Email", p.getEmail());
                    request.getSession().setAttribute("Estado", p.getEstadoo());
                                     
                    List<Granja> datosgenerales=dao.listaDatosGenerales();
                    for (Granja listadodatosgenerales:datosgenerales)
                    {
                        request.getSession().setAttribute("TotalAnimales",listadodatosgenerales.getTotal()); 
                        request.getSession().setAttribute("Enfermas",listadodatosgenerales.getEnfermas()); 
                        request.getSession().setAttribute("Fallecidas",listadodatosgenerales.getFallecidas());  
                    }
                    
                    request.getRequestDispatcher("Principal.jsp").forward(request, response);
                } else {
                    request.getSession().setAttribute("persona", p);
                    request.getSession().setAttribute("Logueado", null);
                    request.getRequestDispatcher("index.jsp").forward(request, response);
                }
                break;
                
            case "Salir":
                request.getSession().setAttribute("Logueado", null);
                request.getSession().setAttribute("IdCodigo", null);
                request.getSession().setAttribute("Nombre", null);
                request.getSession().setAttribute("Login", null);
                request.getSession().setAttribute("contra", null);
                request.getSession().setAttribute("Email", null);
                request.getSession().setAttribute("Estado", null);
                request.getSession().setAttribute("IdPrivilegio", null);
                request.getSession().setAttribute("ListadoGanado", null);

                request.getRequestDispatcher("index.jsp").forward(request, response);
                break;
                 
            case "ListarGanado":
                request.getSession().setAttribute("ListadoMadres", dao.listarMadres());
                request.getSession().setAttribute("ListadoMadres2", dao.listarMadres());
                request.getSession().setAttribute("ListadoComida", dao.listarComida());
                request.getSession().setAttribute("ListadoComida2", dao.listarComida());
                request.getSession().setAttribute("ListadoCategoria", dao.listarCategoria());
                request.getSession().setAttribute("ListadoCategoria2", dao.listarCategoria());
                request.getRequestDispatcher("Ganado.jsp").forward(request, response);
                break;
                
            case "ListarTablaGanado":
                List<Animal> datosganado=dao.listarGanado();
                try {
                           
                    com.google.gson.JsonObject gson = new JsonObject();
                    JsonArray array = new JsonArray();
                    for(Animal listadoganado:datosganado) {
                        JsonObject item = new JsonObject();

                        String salud = "";
                        if (listadoganado.isSalud()) {
                            salud = "Sano";
                        } else {
                            salud = "Grave";
                        }
                        String madre = listadoganado.getCodMadre();
                        if (madre == null) {
                            madre = "No";
                        }
                        String gestacion = String.valueOf(listadoganado.getGestacion());
                        if (gestacion.equals("0")) {
                            gestacion = "Nunca";
                        }
                        else{
                            gestacion="Si";
                        }
                        item.addProperty("ID", listadoganado.getCodigo());
                        item.addProperty("Sexo", listadoganado.getSexo());
                        item.addProperty("Salud", salud);
                        item.addProperty("Fechanacimiento", listadoganado.getFechanacimiento());
                        item.addProperty("Madre", madre);
                        item.addProperty("NombreCat", listadoganado.getNombreCat());
                        item.addProperty("Descripcioncomida", listadoganado.getDescripcionComida());
                        item.addProperty("Login", listadoganado.getLogin());
                        item.addProperty("Estado", listadoganado.getEstadoo());
                        item.addProperty("Cantidadproducida", listadoganado.getCantidadproducida());
                        item.addProperty("Gestacion", gestacion);
                        array.add(item);

                    }
                    gson.add("datosganado", array);
                    out.println(gson.toString());
                } catch (Exception ex) {
                    out.print("g");

                }
                break;
            case "ListarTablaGestacion":
                List<Animal> datosgestacion=dao.listaEnGestacion();
                try {
                    String estado = "";
                    String tiempo ="";
                    com.google.gson.JsonObject gsongest = new JsonObject();
                    JsonArray arraygest = new JsonArray();
                    for(Animal listadoengestacion:datosgestacion) {
                        JsonObject itemges = new JsonObject();
                        
                        if(listadoengestacion.isEstadogestacion())
                        {
                           estado="Estable";
                        }
                        else
                        {
                           estado="Grave";
                        }
                        tiempo=String.valueOf(listadoengestacion.getTiempo())+" días";
                        
                        itemges.addProperty("Vaca", listadoengestacion.getCodigo());
                        itemges.addProperty("id", listadoengestacion.getGestacion());
                        itemges.addProperty("Descripcion", listadoengestacion.getDescripcionGestacion());
                        itemges.addProperty("Tiempofertil", tiempo);
                        itemges.addProperty("Embarazos", listadoengestacion.getEmbarazos());
                        itemges.addProperty("Estado", estado);
                      
                        arraygest.add(itemges);

                    }
                    gsongest.add("datosengestacion", arraygest);
                    out.println(gsongest.toString());
                } catch (Exception ex) {
                    out.print("g");

                }
                break;
            case "ListarTablaProduccion":
                List<Animal> datosproduccion=dao.listarProduccion();
                try {
                    com.google.gson.JsonObject gson1 = new JsonObject();
                    JsonArray array1 = new JsonArray();

                    for (Animal listadoproduccion:datosproduccion) {
                        JsonObject item2 = new JsonObject();
                        item2.addProperty("ID", listadoproduccion.getCodigo());
                        item2.addProperty("Cantidadproducida", listadoproduccion.getCantidadproducida());
                        item2.addProperty("IDProduccion", listadoproduccion.getIdProduccion());
                        array1.add(item2);
                    }
                    gson1.add("datosproduccion", array1);
                    out.println(gson1.toString());

                } catch (Exception ex) {
                    out.print("g");

                }
                break;
            case "ListarGanadoEnfermo":
                List<Animal> datosGanadoEnfermo=dao.listarGanadoEnfermo();
                try {
                    com.google.gson.JsonObject gsongansick = new JsonObject();
                    JsonArray arraygansick = new JsonArray();

                    for (Animal listadoganadoenfermo:datosGanadoEnfermo) {
                        JsonObject itemgansick = new JsonObject();
                        itemgansick.addProperty("ID", listadoganadoenfermo.getIdganado());
                        itemgansick.addProperty("Vaca", listadoganadoenfermo.getCodigo());
                        itemgansick.addProperty("Descripcion", listadoganadoenfermo.getDescripcionEnfermedad());
                        arraygansick.add(itemgansick);
                    }
                    gsongansick.add("datosgansick", arraygansick);
                    out.println(gsongansick.toString());

                } catch (Exception ex) {
                    out.print("g");

                } 
                break;
            case "InsertarGanado":
                a = new Animal();
                a.setCodigo(request.getParameter("txtCodigo"));
                a.setCodMadre(request.getParameter("cboMadre"));
                a.setSexo(request.getParameter("cboSexo"));
                boolean Salud = Boolean.valueOf(request.getParameter("chkSalud"));
                if (Salud) {
                    a.setSalud(true);
                } else {
                    a.setSalud(false);
                }
                a.setFechanacimiento(request.getParameter("txtFechanacimiento"));
                a.setIdCat(Integer.parseInt(request.getParameter("cboCategoria")));
                a.setIdcomida(Integer.parseInt(request.getParameter("cboAlimentacion")));
                a.setIduser(Integer.parseInt(request.getSession().getAttribute("IdCodigo").toString()));
                int estado = Integer.parseInt(request.getParameter("cboEstado"));
                a.setEstado(estado);
                if (estado == 1) {
                    a.setCantidadproducida(Double.parseDouble(request.getParameter("txtCantidad")));
                    a.setHorra(false);
                } else if (estado == 2) {
                    a.setCantidadproducida(0);
                    a.setHorra(true);
                } else {
                    a.setCantidadproducida(0);
                    a.setHorra(false);

                }
                r = dao.agregarGanado(a.getCodigo(), a.getCodMadre(), a.getSexo(), a.isSalud(), a.getFechanacimiento(), a.getIdCat(), a.getIdcomida(), a.getEstado(), a.getIduser(), a.getCantidadproducida(), a.isHorra());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaAddGanado", "1");
                } else {
                    request.getSession().setAttribute("RespuestaAddGanado", "-1");
                }
                request.getSession().setAttribute("ListadoMadres", dao.listarMadres());
                request.getSession().setAttribute("ListadoMadres2", dao.listarMadres());
                request.getSession().setAttribute("ListadoComida", dao.listarComida());
                request.getSession().setAttribute("ListadoComida2", dao.listarComida());
                request.getSession().setAttribute("ListadoCategoria", dao.listarCategoria());
                request.getSession().setAttribute("ListadoCategoria2", dao.listarCategoria());
                request.getRequestDispatcher("Ganado.jsp").forward(request, response);
                break;
            case "EditarGanado":
                a = new Animal();
                a.setIdganado(Integer.parseInt(request.getParameter("txtCodigoold")));
                a.setCodigo(request.getParameter("txtCodigo"));
                a.setCodMadre(request.getParameter("cboMadre"));
                a.setSexo(request.getParameter("cboSexo"));
                boolean Salud1 = Boolean.valueOf(request.getParameter("chkSalud"));
                if (Salud1) {
                    a.setSalud(true);
                } else {
                    a.setSalud(false);
                }
                a.setFechanacimiento(request.getParameter("txtFechanacimiento"));
                a.setIdCat(Integer.parseInt(request.getParameter("cboCategoria")));
                a.setIdcomida(Integer.parseInt(request.getParameter("cboAlimentacion")));
                a.setIduser(Integer.parseInt(request.getSession().getAttribute("IdCodigo").toString()));
                int estado1 = Integer.parseInt(request.getParameter("cboEstado"));
                a.setEstado(estado1);
                if (estado1 == 1) {
                    a.setCantidadproducida(Double.parseDouble(request.getParameter("txtCantidad")));
                    a.setHorra(false);
                } else if (estado1 == 2) {
                    a.setCantidadproducida(0);
                    a.setHorra(true);
                } else {
                    a.setCantidadproducida(0);
                    a.setHorra(false);

                }
                r = dao.actualizarGanado(a.getIdganado(),a.getCodigo(), a.getCodMadre(), a.getSexo(), a.isSalud(), a.getFechanacimiento(), a.getIdCat(), a.getIdcomida(), a.getEstado(), a.getIduser(), a.getCantidadproducida(), a.isHorra());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaEditGanado", "1");
                } else {
                    request.getSession().setAttribute("RespuestaEditGanado", "-1");
                }
                request.getSession().setAttribute("ListadoMadres", dao.listarMadres());
                request.getSession().setAttribute("ListadoMadres2", dao.listarMadres());
                request.getSession().setAttribute("ListadoComida", dao.listarComida());
                request.getSession().setAttribute("ListadoComida2", dao.listarComida());
                request.getSession().setAttribute("ListadoCategoria", dao.listarCategoria());
                request.getSession().setAttribute("ListadoCategoria2", dao.listarCategoria());
                request.getRequestDispatcher("Ganado.jsp").forward(request, response);
                break;
            
            case "EliminarGanado":
                a = new Animal();
                a.setCodigo(request.getParameter("CodigoGanado"));
                r = dao.eliminarGanado(a.getCodigo());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaDelGanado", "1");
                } else {
                    request.getSession().setAttribute("RespuestaDelGanado", "-1");
                }
                request.getSession().setAttribute("ListadoMadres", dao.listarMadres());
                request.getSession().setAttribute("ListadoMadres2", dao.listarMadres());
                request.getSession().setAttribute("ListadoComida", dao.listarComida());
                request.getSession().setAttribute("ListadoComida2", dao.listarComida());
                request.getSession().setAttribute("ListadoCategoria", dao.listarCategoria());
                request.getSession().setAttribute("ListadoCategoria2", dao.listarCategoria());
                request.getRequestDispatcher("Ganado.jsp").forward(request, response);
                break;
                
            case "EditarProduccion":
                a = new Animal();
                a.setCantidadproducida(Double.parseDouble(request.getParameter("txtCantidadpr")));
                a.setIdProduccion(Integer.parseInt(request.getParameter("txtIdprod")));
                r = dao.editarProduccion(a.getIdProduccion(),a.getCantidadproducida());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaEditProdu", "1");
                } else {
                    request.getSession().setAttribute("RespuestaEditProdu", "-1");
                }
                request.getRequestDispatcher("Produccion.jsp").forward(request, response);
                break;
            case "InsertarControlGestacion":
                a=new Animal();
                a.setIdganado(Integer.parseInt(request.getParameter("cboVaca")));
                a.setTiempo(Integer.parseInt(request.getParameter("txtTiempo")));
                a.setFecha(request.getParameter("txtFecha"));
                a.setIduser(Integer.parseInt(request.getSession().getAttribute("IdCodigo").toString()));
                r=dao.agregarControlGestacion(a.getIdganado(), a.getTiempo(), a.getFecha(),a.getIduser());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaAddGest", "1");
                } else {
                    request.getSession().setAttribute("RespuestaAddGest", "-1");
                }
                request.getRequestDispatcher("Gestacion.jsp").forward(request, response);
                break;
            case "CurarGanado":
                a = new Animal();
                a.setIdganado(Integer.parseInt(request.getParameter("IDGanado")));
                r=dao.curarGanado(a.getIdganado());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaCuraGan", "1");
                } else {
                    request.getSession().setAttribute("RespuestaCuraGan", "-1");
                }
                request.getRequestDispatcher("GanadoEnfermedades.jsp").forward(request, response);
                break;
            case "EditarEstadoEmbarazo":
                a=new Animal();
                a.setGestacion(Integer.parseInt(request.getParameter("txtIdges")));
                boolean estadoembarazo = Boolean.valueOf(request.getParameter("chkEstado"));
                if (estadoembarazo) {
                    a.setEstadogestacion(true);
                } else {
                    a.setEstadogestacion(false);
                }
                r=dao.editarEstadoGestacion(a.getGestacion(),a.isEstadogestacion());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaEstadoGest", "1");
                } else {
                    request.getSession().setAttribute("RespuestaEstadoGest", "-1");
                }
                request.getRequestDispatcher("Gestacion.jsp").forward(request, response);
                break;
                case "ListaVacas":
                List<Animal> datosVacas=dao.listarVacas();
                try {
                    com.google.gson.JsonObject gsonva = new JsonObject();
                    JsonArray arrayva = new JsonArray();

                    for (Animal listadoVacas:datosVacas) {
                        JsonObject itemVacas = new JsonObject();
                        itemVacas.addProperty("ID", listadoVacas.getIdganado());
                        itemVacas.addProperty("Vaca", listadoVacas.getCodigo());

                        arrayva.add(itemVacas);
                    }
                    gsonva.add("datosVacas", arrayva);
                    out.println(gsonva.toString());

                } catch (Exception ex) {

                }
                break;
            case "EliminaGestacion":
                a=new Animal();
                a.setGestacion(Integer.parseInt(request.getParameter("CodigoGest")));
                r= dao.borrarGestacion(a.getGestacion());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaDelGest", "1");
                } else {
                    request.getSession().setAttribute("RespuestaDelGest", "-1");
                }
                request.getRequestDispatcher("Gestacion.jsp").forward(request, response);
                break;
            case "ListaPrivilegios":
                List<Persona> datosPrivilegios=dao.listarPrivilegios();
                try {
                    com.google.gson.JsonObject gsonpri = new JsonObject();
                    JsonArray arrayPri = new JsonArray();

                    for (Persona listadoPrivilegios:datosPrivilegios) {
                        JsonObject itemPri = new JsonObject();
                        itemPri.addProperty("IdPrivilegio", listadoPrivilegios.getIdPrivilegio());
                        itemPri.addProperty("Nombre", listadoPrivilegios.getNombrePrivilegio());

                        arrayPri.add(itemPri);
                    }
                    gsonpri.add("datosPrivilegios", arrayPri);
                    out.println(gsonpri.toString());

                } catch (Exception ex) {

                }
                break;
                
              
            case "InsertarUsuario":
                p = new Persona();
                p.setNombre(request.getParameter("txtNombre"));
                p.setLogin(request.getParameter("txtLogin"));
                p.setPassword(request.getParameter("txtPassword"));
                p.setEmail(request.getParameter("txtEmail"));
                p.setIdPrivilegio(Integer.parseInt(request.getParameter("cboPrivilegio")));
                boolean estadous = Boolean.valueOf(request.getParameter("chkEstado"));
                if (estadous) {
                    p.setEstado(true);
                } else {
                    p.setEstado(false);
                }
                r = dao.agregarUsuario(p.getNombre(),p.getLogin(),p.getPassword(),p.getEmail(), p.isEstado(), p.getIdPrivilegio());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaAddUs", "1");
                } else {
                    request.getSession().setAttribute("RespuestaAddUs", "-1");
                }
                request.getRequestDispatcher("Principal.jsp").forward(request, response);
                break;
                
            case "Actualizarusuario":
                p = new Persona();
                p.setIdUsuario(Integer.parseInt(request.getParameter("txtIdUs")));
                p.setNombre(request.getParameter("txtNombre"));
                p.setLogin(request.getParameter("txtLogin"));
                p.setPassword(request.getParameter("txtPassword"));
                p.setEmail(request.getParameter("txtEmail"));
                p.setIdPrivilegio(Integer.parseInt(request.getParameter("cboPrivilegio")));
                p.setOp(1);
                boolean estadous1 = Boolean.valueOf(request.getParameter("chkEstado"));
                if (estadous1) {
                    p.setEstado(true);
                } else {
                    p.setEstado(false);
                }
                r = dao.actualizarUsuario(p.getIdUsuario(),p.getNombre(), p.getLogin(), p.getPassword(), p.getEmail(), p.isEstado(), p.getIdPrivilegio(),p.getOp());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaEditUs", "1");
                } else {
                    request.getSession().setAttribute("RespuestaEditUs", "-1");
                }
                request.getRequestDispatcher("Usuarios.jsp").forward(request, response);
                break;
                
            case "EditarPerfil":
                p = new Persona();
                p.setIdUsuario(Integer.parseInt(request.getParameter("txtIdUs")));
                p.setNombre(request.getParameter("txtNombre"));
                p.setLogin(request.getParameter("txtLogin"));
                p.setPassword(request.getParameter("txtPassword"));
                p.setEmail(request.getParameter("txtEmail"));
                p.setOp(2);
               
                r = dao.actualizarUsuario(p.getIdUsuario(),p.getNombre(),p.getLogin(), p.getPassword(),p.getEmail(),true,0,p.getOp());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaPerfUs", "1");
                    request.getSession().setAttribute("Nombre", p.getNombre());
                    request.getSession().setAttribute("Login", p.getLogin());
                    request.getSession().setAttribute("contra", p.getPassword());
                    request.getSession().setAttribute("Email", p.getEmail());
                } else {
                    request.getSession().setAttribute("RespuestaPerfUs", "-1");
                }
                request.getRequestDispatcher("Principal.jsp").forward(request, response);
                
                break;
            case "EliminarUsuario":
                p=new Persona();
                p.setIdUsuario(Integer.parseInt(request.getParameter("CodigoUs")));
                r = dao.eliminarUsuario(p.getIdUsuario());
                if (r != -1) {
                    request.getSession().setAttribute("RespuestaDelUs", "1");
                } else {
                    request.getSession().setAttribute("RespuestaDelUs", "-1");
                }
                request.getRequestDispatcher("Usuarios.jsp").forward(request, response);
                break;
            case "ListarTablaUsuario":
                List<Persona> datosUsuarios=dao.listarUsuarios();
                try {
                    com.google.gson.JsonObject gsonus = new JsonObject();
                    JsonArray arrayus = new JsonArray();

                    for (Persona listadousuarios:datosUsuarios) {
                        JsonObject itemus = new JsonObject();
                        itemus.addProperty("ID", listadousuarios.getIdUsuario());
                        itemus.addProperty("Nombre", listadousuarios.getNombre());
                        itemus.addProperty("Login", listadousuarios.getLogin());
                        itemus.addProperty("Password", listadousuarios.getPassword());
                        itemus.addProperty("Email", listadousuarios.getEmail());
                        itemus.addProperty("Estado",listadousuarios.getEstadoo());
                        itemus.addProperty("Privilegio", listadousuarios.getNombrePrivilegio());
                        itemus.addProperty("Fecha", listadousuarios.getFecha());
                        arrayus.add(itemus);
                    }
                    gsonus.add("datosusuarios", arrayus);
                    out.println(gsonus.toString());

                } catch (Exception ex) {
                    out.print("g");

                }
                break;    
            case "Eventos":
                request.getSession().setAttribute("ListaEventos",dao.listarEventos());
                request.getRequestDispatcher("Calendario.jsp").forward(request, response);
                break;
            case "AgregarEventos":
                p=new Persona();
                p.setTitle(request.getParameter("txtTitulo"));
                p.setDescripcion(request.getParameter("txtDescripcion"));
                p.setColor(request.getParameter("txtColor"));
                p.setTextColor(request.getParameter("txtTexColor"));
                String Fecha=request.getParameter("txtFecha")+"T"+request.getParameter("txtHora")+":00.000";
                p.setStart(Fecha);
                p.setEnd(Fecha); 
                p.setIdUsuario(Integer.parseInt(request.getSession().getAttribute("IdCodigo").toString()));
                r=dao.agregarEvento(p.getTitle(),p.getDescripcion(),p.getColor(),p.getTextColor(),p.getStart(),p.getEnd(),p.getIdUsuario());
                if (r != -1) {
                    request.getSession().setAttribute("EventoInser", "1");
                } else {
                    request.getSession().setAttribute("EventoInser", "-1");
                }   
                request.getRequestDispatcher("Controlador?accion=Eventos").forward(request, response);
                break;
            case "EditarEventos":
                p=new Persona();
                p.setIdEvento(Integer.parseInt(request.getParameter("txtID")));
                p.setTitle(request.getParameter("txtTitulo"));
                p.setDescripcion(request.getParameter("txtDescripcion"));
                p.setColor(request.getParameter("txtColor"));
                p.setTextColor(request.getParameter("txtTexColor"));
                String Fecha1=request.getParameter("txtFecha")+"T"+request.getParameter("txtHora")+":00.000";
                p.setStart(Fecha1);
                p.setEnd(Fecha1); 
                r=dao.actualizarEvento(p.getIdEvento(),p.getTitle(),p.getDescripcion(),p.getColor(),p.getTextColor(),p.getStart(),p.getEnd());
                if (r != -1) {
                    request.getSession().setAttribute("EventoEdit", "1");
                } else {
                    request.getSession().setAttribute("EventoEdit", "-1");
                }              
                request.getRequestDispatcher("Controlador?accion=Eventos").forward(request, response);
                break;
            case "EliminarEventos":
                p=new Persona();
                p.setIdEvento(Integer.parseInt(request.getParameter("ID")));
                r=dao.eliminarEvento(p.getIdEvento());
                if (r != -1) {
                    request.getSession().setAttribute("EventoDel", "1");
                } else {
                    request.getSession().setAttribute("EventoDel", "-1");
                }   
                request.getRequestDispatcher("Controlador?accion=Eventos").forward(request, response);
                break;
            case "DatosGenerales":
                List<Granja> datosgenerales=dao.listaDatosGenerales();
                try {
                    com.google.gson.JsonObject gsondatosgenerales = new JsonObject();
                    JsonArray arrayatosgenerales = new JsonArray();

                    for (Granja listadodatosgenerales:datosgenerales) {
                        JsonObject itematosgenerales = new JsonObject();
                        itematosgenerales.addProperty("Total", listadodatosgenerales.getTotal());
                        itematosgenerales.addProperty("Machos", listadodatosgenerales.getMachos());
                        itematosgenerales.addProperty("Hembras", listadodatosgenerales.getHembras());
                        itematosgenerales.addProperty("Teneros", listadodatosgenerales.getTerneros());
                        itematosgenerales.addProperty("Novillos", listadodatosgenerales.getNovillos());
                        itematosgenerales.addProperty("Adultos", listadodatosgenerales.getAdultas());
                        itematosgenerales.addProperty("Cargadas", listadodatosgenerales.getCargadas());
                        itematosgenerales.addProperty("Enfermas", listadodatosgenerales.getEnfermas());
                        itematosgenerales.addProperty("TotalProduciendo", listadodatosgenerales.getTotalProduciendo());
                        itematosgenerales.addProperty("Horras", listadodatosgenerales.getHorras());
                        itematosgenerales.addProperty("NoProduciendo", listadodatosgenerales.getNoProduciendo());
                        itematosgenerales.addProperty("Fallecidas", listadodatosgenerales.getFallecidas());
                        arrayatosgenerales.add(itematosgenerales);
                    }
                    gsondatosgenerales.add("datosgenerales", arrayatosgenerales);
                    out.println(gsondatosgenerales.toString());

                } catch (Exception ex) {
                    out.print("g");

                }
                break;
                
        }
    }
  

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (Exception_Exception ex) {
            Logger.getLogger(Controlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (Exception_Exception ex) {
            Logger.getLogger(Controlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
