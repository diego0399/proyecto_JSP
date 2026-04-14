/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Clases;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.*;

public class PersonaDAO {

    Connection conex;
    ConexionSql cn = new ConexionSql();
    CallableStatement st;
    ResultSet rs;
    int r = 0;

    public Persona ValidarUsuario(Persona p) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ValidarUsuario(?,?,?)}");
            st.setString(1, p.getLogin());
            st.setString(2, p.getPassword());
            st.setString(3, "Pr09r@4");
            rs = st.executeQuery();
            if (rs.next()) {//Si hay datos en el RS
                r = rs.getInt("IDusuario");
                if (r > 0) {
                    p.setIdUsuario(rs.getInt("IDusuario"));
                    p.setNombre(rs.getString("Nombre"));
                    p.setLogin(rs.getString("Login"));
                    p.setPassword(rs.getString("contra"));
                    p.setEmail(rs.getString("Email"));
                    p.setEstado(rs.getBoolean("Estado"));
                    p.setIdPrivilegio(rs.getInt("IDPrivilegio"));
                } else {
                    p.setIdUsuario(-1);
                }
            }
            return p;
        } catch (Exception ex) {
            p.setNombre(ex.getMessage());
            return p;
        }
    }

    public List<Animal> ListarGanado() {
        List<Animal> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_Listarganado()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setCodigo(rs.getString("ID"));
                a.setSexo(rs.getString("Sexo"));
                a.setSalud(rs.getBoolean("Salud"));
                a.setFechanacimiento(rs.getString("Fechanacimiento"));
                a.setCodMadre(rs.getString("Madre"));
                a.setNombreCat(rs.getString("NombreCat"));
                a.setDescripcionComida(rs.getString("Descripcioncomida"));
                a.setLogin(rs.getString("Login"));
                a.setEstadoo(rs.getString("Estado"));
                a.setCantidadproducida(rs.getDouble("Cantidadproducida"));
                a.setGestacion(rs.getInt("Gestacion"));
                datos.add(a);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }

    public List<Animal> ListarMadres() {
        List<Animal> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListaMadres()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setCodMadre(rs.getString("ID"));
                datos.add(a);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }
    
    public List<Animal> ListarEnGestacion() {
        List<Animal> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarGestacion()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setCodigo(rs.getString("Vaca"));
                a.setGestacion(rs.getInt("id"));
                a.setDescripcionGestacion(rs.getString("Descripcion"));
                a.setEmbarazos(rs.getInt("Embarazos"));
                a.setEstadogestacion(rs.getBoolean("Estado"));
                a.setTiempo(rs.getInt("Tiempofertil"));
                datos.add(a);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }
    
    public List<Animal> ListarVacas() {
        List<Animal> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarVacas()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setIdganado(rs.getInt("ID"));
                a.setCodigo(rs.getString("Vaca"));
                datos.add(a);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }

    public List<Animal> ListarComida() {
        List<Animal> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarComida()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setIdcomida(rs.getInt("IDComida"));
                a.setDescripcionComida(rs.getString("Descripcioncomida"));
                a.setPesodesaco(rs.getDouble("Pesodesaco"));
                datos.add(a);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }

    public List<Animal> ListarCategoria() {
        List<Animal> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarCategoria()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setIdCat(rs.getInt("IDCat"));
                a.setNombreCat(rs.getString("NombreCat"));
                datos.add(a);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }

    public List<Animal> ListarProduccion() {
        List<Animal> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarProduccion()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setCodigo(rs.getString("ID"));
                a.setCantidadproducida(rs.getDouble("Cantidadproducida"));
                a.setIdProduccion(rs.getInt("IDProduccion"));
                datos.add(a);
            }
            return datos;

        } catch (Exception ex) {
            return datos;
        }
    }

    public List<Animal> ListarGanadoEnfermo() {
        List<Animal> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarGanadoEnfermo()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setIdganado(rs.getInt("ID"));
                a.setCodigo(rs.getString("Vaca"));
                a.setDescripcionEnfermedad(rs.getString("Descripcion"));
                datos.add(a);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }

    public int InsertarGanado(Animal a) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_INGRESARGANADO(?,?,?,?,?,?,?,?,?,?,?,?)}");
            st.setString(1, a.getCodigo());
            st.setString(2, a.getCodMadre());
            st.setString(3, a.getSexo());
            st.setBoolean(4, a.getSalud());
            st.setString(5, a.getFechanacimiento());
            st.setInt(6, a.getIdCat());
            st.setInt(7, a.getIdcomida());
            st.setInt(8, a.getEstado());
            st.setInt(9, a.getIduser());
            st.setDouble(10, a.getCantidadproducida());
            st.setBoolean(11, a.getHorra());

            st.registerOutParameter(12, Types.INTEGER);
            st.execute();
            r = st.getInt(12);//Código del nuevo usuario
            return r;

        } catch (Exception ex) {
            return -1;
        }
    }
    

    public int ActualizarGanado(Animal a) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ActualizarGanado(?,?,?,?,?,?,?,?,?,?,?,?,?)}");
            st.setInt(1, a.getIdganado());
            st.setString(2, a.getCodigo());
            st.setString(3, a.getCodMadre());
            st.setString(4, a.getSexo());
            st.setBoolean(5, a.getSalud());
            st.setString(6, a.getFechanacimiento());
            st.setInt(7, a.getIdCat());
            st.setInt(8, a.getIdcomida());
            st.setInt(9, a.getEstado());
            st.setInt(10, a.getIduser());
            st.setDouble(11, a.getCantidadproducida());
            st.setBoolean(12, a.getHorra());

            st.registerOutParameter(13, Types.INTEGER);
            st.execute();
            r = st.getInt(13);//Código del nuevo usuario
            return r;

        } catch (Exception ex) {
            return -1;
        }
    }

    public int EliminarGanado(Animal a) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_Eliminarganado(?,?)}");
            st.setString(1, a.getCodigo());
            st.registerOutParameter(2, Types.INTEGER);
            st.execute();
            r = st.getInt(2);//Código a eliminar
            return r;

        } catch (Exception ex) {
            return -1;

        }
    }
     public int AgregarControlGestacion(Animal a) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_AgregarControlGestacion(?,?,?,?,?)}");
            st.setInt(1, a.getIdganado());
            st.setInt(2, a.getTiempo());
            st.setString(3, a.getFecha());
            st.setInt(4, a.getIduser());

            st.registerOutParameter(5, Types.INTEGER);
            st.execute();
            r = st.getInt(5);
            return r;

        } catch (Exception ex) {
            return -1;
        }
    }
     public int EditarEstadoGestacion(Animal a) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_EstadoParto(?,?,?)}");
            st.setInt(1, a.getGestacion());
            st.setBoolean(2, a.isEstadogestacion());
            st.registerOutParameter(3, Types.INTEGER);
            st.execute();
            r = st.getInt(3);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }
     
     public int BorrarGestacion(Animal a) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_BorrarDetalleGestacion(?,?)}");
            st.setInt(1, a.getGestacion());
            st.registerOutParameter(2, Types.INTEGER);
            st.execute();
            r = st.getInt(2);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }


    public int EditarProduccion(Animal a) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_Editarproduccion(?,?,?)}");
            st.setInt(1, a.getIdProduccion());
            st.setDouble(2, a.getCantidadproducida());
            st.registerOutParameter(3, Types.INTEGER);
            st.execute();
            r = st.getInt(3);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }
    
    
    public int CurarGanado(Animal a) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_CurarGanado(?,?)}");
            st.setInt(1, a.getIdganado());
            st.registerOutParameter(2, Types.INTEGER);
            st.execute();
            r = st.getInt(2);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }

    public List<Persona> ListarPrivilegios() {
        List<Persona> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListaPrivilegios()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Persona p =new Persona();
                p.setIdPrivilegio(rs.getInt("IdPrivilegio"));
                p.setNombrePrivilegio(rs.getString("Nombre"));
                datos.add(p);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }

    public int AgregarUsuario(Persona p) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_AgregarUsuarios(?,?,?,?,?,?,?,?)}");
            st.setString(1, p.getNombre());
            st.setString(2, p.getLogin());
            st.setString(3, p.getPassword());
            st.setString(4, p.getEmail());
            st.setBoolean(5, p.getEstado());
            st.setInt(6, p.getIdPrivilegio());
            st.setString(7, "Pr09r@4");
            st.registerOutParameter(8, Types.INTEGER);
            st.execute();
            r = st.getInt(8);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }

    public int ActualizarUsuario(Persona p) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ModificarUsuarios(?,?,?,?,?,?,?,?,?,?)}");
            st.setInt(1, p.getIdUsuario());
            st.setString(2, p.getNombre());
            st.setString(3, p.getLogin());
            st.setString(4, p.getPassword());
            st.setString(5, "Pr09r@4");
            st.setString(6, p.getEmail());
            st.setBoolean(7, p.getEstado());
            st.setInt(8, p.getIdPrivilegio());
            st.setInt(9, p.getOp());
            st.registerOutParameter(10, Types.INTEGER);
            st.execute();
            r = st.getInt(10);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }

    public int EliminarUsuario(Persona p) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_EliminarUsuarios(?,?)}");
            st.setInt(1, p.getIdUsuario());
            st.registerOutParameter(2, Types.INTEGER);
            st.execute();
            r = st.getInt(2);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }

    public List<Persona> ListarUsuarios() {
        List<Persona> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarUsuarios(?)}");
            st.setString(1, "Pr09r@4");
            rs = st.executeQuery();
            while (rs.next()) {
                Persona p =new Persona();
                p.setIdUsuario(rs.getInt("IDusuario"));
                p.setNombre(rs.getString("Nombre"));
                p.setLogin(rs.getString("Login"));
                p.setPassword(rs.getString("contra"));
                p.setEmail(rs.getString("Email"));
                p.setEstadoo(rs.getString("Estado"));
                p.setNombrePrivilegio(rs.getString("Privilegio"));
                p.setFecha(rs.getString("Fecha"));
                datos.add(p);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }

    public List<Persona> ListarEventos() {
        List<Persona> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarEventos()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Persona p =new Persona();
                p.setIdEvento(rs.getInt("id"));
                p.setTitle(rs.getString("title"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setColor(rs.getString("color"));
                p.setTextColor(rs.getString("textColor"));
                p.setStart(rs.getString("start"));
                p.setEnd(rs.getString("end"));
                p.setLogin(rs.getString("Login"));
                datos.add(p);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    }

    public int AgregarEvento(Persona p) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_AgregarEvento(?,?,?,?,?,?,?,?)}");
            st.setString(1, p.getTitle());
            st.setString(2, p.getDescripcion());
            st.setString(3, p.getColor());
            st.setString(4, p.getTextColor());
            st.setString(5, p.getStart());
            st.setString(6, p.getEnd());
            st.setInt(7,p.getIdUsuario());
            st.registerOutParameter(8, Types.INTEGER);
            st.execute();
            r = st.getInt(8);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }

    public int ActualizarEvento(Persona p) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ActualizarEvento(?,?,?,?,?,?,?,?)}");
            st.setInt(1, p.getIdEvento());
            st.setString(2, p.getTitle());
            st.setString(3, p.getDescripcion());
            st.setString(4, p.getColor());
            st.setString(5, p.getTextColor());
            st.setString(6, p.getStart());
            st.setString(7, p.getEnd());
            st.registerOutParameter(8, Types.INTEGER);
            st.execute();
            r = st.getInt(8);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }

    public int EliminarEvento(Persona p) {
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_EliminarEvento(?,?)}");
            st.setInt(1, p.getIdEvento());
            st.registerOutParameter(2, Types.INTEGER);
            st.execute();
            r = st.getInt(2);
            return r;
        } catch (Exception ex) {
            return -1;
        }
    }
    
    public List<Granja> ListaDatosGenerales()
    {
        List<Granja> datos = new ArrayList<>();
        try {
            conex = cn.getConexionSql();
            st = conex.prepareCall("{call SP_ListarDatosGenerales()}");
            rs = st.executeQuery();
            while (rs.next()) {
                Granja g = new Granja();
                g.setTotal(rs.getInt("Total"));
                g.setMachos(rs.getInt("Machos"));
                g.setHembras(rs.getInt("Hembras"));
                g.setTerneros(rs.getInt("Terneros"));
                g.setNovillos(rs.getInt("Novillos"));
                g.setAdultas(rs.getInt("Adultos"));
                g.setCargadas(rs.getInt("Cargadas"));
                g.setEnfermas(rs.getInt("Enfermas"));
                g.setHorras(rs.getInt("Horras"));
                g.setNoProduciendo(rs.getInt("NoProduciendo"));
                g.setTotalProduciendo(rs.getInt("TotalProduciendo"));
                g.setFallecidas(rs.getInt("Fallecidas"));
                datos.add(g);
            }
            return datos;
        } catch (Exception ex) {
            return datos;
        }
    
    }
}
