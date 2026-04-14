/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Servicios;

import Clases.*;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import java.util.*;

/**
 *
 * @author PC
 */
@WebService(serviceName = "wsDatos")
public class wsDatos {
    Persona p;
    Animal a;  
    int r=0;

    @WebMethod(operationName = "ValidarAcceso")
    public Persona ValidarUsuario(@WebParam(name = "Login") String Login, @WebParam(name = "Password") String Password) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        p=new Persona();
        p.setLogin(Login);
        p.setPassword(Password);
        p= dao.ValidarUsuario(p);
        return p;
    }
    @WebMethod(operationName = "AgregarGanado")
    public int InsertarGanado(@WebParam(name = "Codigo") String Codigo, @WebParam(name = "CodMadre") String CodMadre,@WebParam(name = "Sexo") String Sexo, @WebParam(name = "Salud") Boolean Salud,@WebParam(name = "Fechanacimiento") String Fechanacimiento, @WebParam(name = "idCat") Integer idCat,@WebParam(name = "idComida") Integer idComida,@WebParam(name = "Estado") Integer Estado,@WebParam(name = "idUser") Integer idUser,@WebParam(name = "Cantidadproducida") Double Cantidadproducida,@WebParam(name = "Horra") Boolean Horra) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        a=new Animal();
        a.setCodigo(Codigo);
        a.setCodMadre(CodMadre);
        a.setSexo(Sexo);
        a.setSalud(Salud);
        a.setFechanacimiento(Fechanacimiento);
        a.setIdCat(idCat);
        a.setIdcomida(idComida);
        a.setEstado(Estado);
        a.setIduser(idUser);
        a.setCantidadproducida(Cantidadproducida);
        a.setHorra(Horra);
        r=dao.InsertarGanado(a);
        return r;
    }
    @WebMethod(operationName = "AgregarControlGestacion")
    public int AgregarControlGestacion(@WebParam(name = "idGanado") Integer Codigo,@WebParam(name = "Tiempofertil") Integer Tiempo,@WebParam(name = "Fecha") String Fecha,@WebParam(name = "User") Integer user) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        a=new Animal();
        a.setIdganado(Codigo);
        a.setTiempo(Tiempo);
        a.setFecha(Fecha);
        a.setIduser(user);
        r=dao.AgregarControlGestacion(a);
        return r;
    }
    @WebMethod(operationName = "BorrarGestacion")
    public int BorrarGestacion(@WebParam(name = "Codigo") Integer Codigo) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        a=new Animal();
        a.setGestacion(Codigo);
        r=dao.BorrarGestacion(a);
        return r;
    }
    
    @WebMethod(operationName = "EditarEstadoGestacion")
    public int EditarEstadoGestacion(@WebParam(name = "Codigo") Integer Codigo,@WebParam(name = "Estado") Boolean Estado) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        a=new Animal();
        a.setGestacion(Codigo);
        a.setEstadogestacion(Estado);
        r=dao.EditarEstadoGestacion(a);
        return r;
    }
    
    @WebMethod(operationName = "ActualizarGanado")
    public int ActualizarGanado(@WebParam(name = "idGanado") Integer idGanado,@WebParam(name = "Codigo") String Codigo, @WebParam(name = "CodMadre") String CodMadre,@WebParam(name = "Sexo") String Sexo, @WebParam(name = "Salud") Boolean Salud,@WebParam(name = "Fechanacimiento") String Fechanacimiento, @WebParam(name = "idCat") Integer idCat,@WebParam(name = "idComida") Integer idComida,@WebParam(name = "Estado") Integer Estado,@WebParam(name = "idUser") Integer idUser,@WebParam(name = "Cantidadproducida") Double Cantidadproducida,@WebParam(name = "Horra") Boolean Horra) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        a=new Animal();
        a.setIdganado(idGanado);
        a.setCodigo(Codigo);
        a.setCodMadre(CodMadre);
        a.setSexo(Sexo);
        a.setSalud(Salud);
        a.setFechanacimiento(Fechanacimiento);
        a.setIdCat(idCat);
        a.setIdcomida(idComida);
        a.setEstado(Estado);
        a.setIduser(idUser);
        a.setCantidadproducida(Cantidadproducida);
        a.setHorra(Horra);
        r=dao.ActualizarGanado(a);
        return r;
    }
    
    @WebMethod(operationName = "EliminarGanado")
    public int EliminarGanado(@WebParam(name = "Codigo") String Codigo) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        a=new Animal();
        a.setCodigo(Codigo);
        r=dao.EliminarGanado(a);
        return r;
    }
    @WebMethod(operationName = "EditarProduccion")
    public int EditarProduccion(@WebParam(name = "idProduccion") Integer idProduccion,@WebParam(name = "CantidadProducida") double CantidadProducida) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        a=new Animal();
        a.setIdProduccion(idProduccion);
        a.setCantidadproducida(CantidadProducida);
        r=dao.EditarProduccion(a);
        return r;
    }
    @WebMethod(operationName = "CurarGanado")
    public int CurarGanado(@WebParam(name = "idGanado") Integer idGanado) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        a=new Animal();
        a.setIdganado(idGanado);
        r=dao.CurarGanado(a);
        return r;
    }
    @WebMethod(operationName = "AgregarUsuario")
    public int InsertarUsuario(@WebParam(name = "Nombre") String Nombre,@WebParam(name="Login") String  Login,@WebParam(name="Password") String Password,@WebParam(name="Email") String Email,@WebParam(name="Estado") Boolean Estado,@WebParam(name="IdPrivilegio") Integer IdPrivilegio) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        p=new Persona();
        p.setNombre(Nombre);
        p.setLogin(Login);
        p.setPassword(Password);
        p.setEmail(Email);
        p.setEstado(Estado);
        p.setIdPrivilegio(IdPrivilegio);
        r=dao.AgregarUsuario(p);
        return r;
    }
    @WebMethod(operationName = "ActualizarUsuario")
    public int ActualizarUsuario(@WebParam(name = "IdUsuario") Integer IdUsuario,@WebParam(name = "Nombre") String Nombre,@WebParam(name="Login") String  Login,@WebParam(name="Password") String Password,@WebParam(name="Email") String Email,@WebParam(name="Estado") Boolean Estado,@WebParam(name="IdPrivilegio") Integer IdPrivilegio,Integer Opcion) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        p=new Persona();
        p.setIdUsuario(IdUsuario);
        p.setNombre(Nombre);
        p.setLogin(Login);
        p.setPassword(Password);
        p.setEmail(Email);
        p.setEstado(Estado);
        p.setIdPrivilegio(IdPrivilegio);
        p.setOp(Opcion);
        r=dao.ActualizarUsuario(p);
        return r;
    }
    @WebMethod(operationName = "EliminarUsuario")
    public int EliminarUsuario(@WebParam(name = "IdUsuario") Integer IdUsuario) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        p=new Persona();
        p.setIdUsuario(IdUsuario);
        r=dao.EliminarUsuario(p);
        return r;
        
    }
    @WebMethod(operationName = "AgregarEvento")
    public int AgregarEvento(@WebParam(name = "Title") String Title,@WebParam(name="Descripcion") String Descripcion,@WebParam(name="Color") String Color,@WebParam(name="TextColor") String TextColor,@WebParam(name="Start") String Start,@WebParam(name="End") String End,@WebParam(name="user") Integer user) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        p=new Persona();
        p.setTitle(Title);
        p.setDescripcion(Descripcion);
        p.setColor(Color);
        p.setTextColor(TextColor);
        p.setStart(Start);
        p.setEnd(End);
        p.setIdUsuario(user);
        r=dao.AgregarEvento(p);
        return r;
    }
    @WebMethod(operationName = "ActualizarEvento")
    public int ActualizarEvento(@WebParam(name = "IdEvento") Integer IdEvento,@WebParam(name = "Title") String Title,@WebParam(name="Descripcion") String Descripcion,@WebParam(name="Color") String Color,@WebParam(name="TextColor") String TextColor,@WebParam(name="Start") String Start,@WebParam(name="End") String End) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        p=new Persona();
        p.setIdEvento(IdEvento);
        p.setTitle(Title);
        p.setDescripcion(Descripcion);
        p.setColor(Color);
        p.setTextColor(TextColor);
        p.setStart(Start);
        p.setEnd(End);
        r=dao.ActualizarEvento(p);
        return r;
    }
    @WebMethod(operationName = "EliminarEvento")
    public int EliminarEvento(@WebParam(name = "IdEvento") Integer IdEvento) throws Exception {
        PersonaDAO dao = new PersonaDAO();
        p=new Persona();
        p.setIdEvento(IdEvento);
        r=dao.EliminarEvento(p);
        return r;
    }
    @WebMethod(operationName = "ListarGanado")
    public List<Animal> ListarGanado() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarGanado();
    }
    @WebMethod(operationName = "ListarMadres")
    public List<Animal> ListarMadres() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarMadres();
    }
    @WebMethod(operationName = "ListarVacas")
    public List<Animal> ListarVacas() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarVacas();
    }
    @WebMethod(operationName = "ListarComida")
    public List<Animal> ListarComida() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarComida();
    }
    @WebMethod(operationName = "ListaEnGestacion")
    public List<Animal> ListarEnGestacion() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarEnGestacion();
    }
    @WebMethod(operationName = "ListarCategoria")
    public List<Animal> ListarCategoria() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarCategoria();
    }
    @WebMethod(operationName = "ListarProduccion")
    public List<Animal> ListarProduccion() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarProduccion();
    }
    @WebMethod(operationName = "ListarGanadoEnfermo")
    public List<Animal> ListarGanadoEnfermo() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarGanadoEnfermo();
    }
    @WebMethod(operationName = "ListarPrivilegios")
    public List<Persona> ListarPrivilegios() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarPrivilegios();
    }
    @WebMethod(operationName = "ListarUsuarios")
    public List<Persona> ListarUsuarios() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarUsuarios();
    }
    @WebMethod(operationName = "ListarEventos")
    public List<Persona> ListarEventos() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListarEventos();
    }   
    @WebMethod(operationName = "ListaDatosGenerales")
    public List<Granja> ListaDatosGenerales() throws Exception {
        PersonaDAO dao = new PersonaDAO();
        return dao.ListaDatosGenerales();
    }  
}
