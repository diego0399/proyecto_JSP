/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Clases;


public class Persona {
    private int IdUsuario;
    private String Nombre;
    private String Login;
    private String Password;
    private String Email;
    private boolean Estado;
    private int IdPrivilegio;
    private int Op;
    private String NombrePrivilegio;
    private String Fecha;
    //Calendario
    private int idEvento;
    private String title;
    private String descripcion;
    private String color;
    private String textColor;
    private String start;
    private String end;
    private String Estadoo;

    public int getIdUsuario() {
        return IdUsuario;
    }

    public void setIdUsuario(int IdUsuario) {
        this.IdUsuario = IdUsuario;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getLogin() {
        return Login;
    }

    public void setLogin(String Login) {
        this.Login = Login;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public boolean getEstado() {
        return Estado;
    }

    public void setEstado(boolean Estado) {
        this.Estado = Estado;
    }

    public int getIdPrivilegio() {
        return IdPrivilegio;
    }

    public void setIdPrivilegio(int IdPrivilegio) {
        this.IdPrivilegio = IdPrivilegio;
    }

    public int getOp() {
        return Op;
    }

    public void setOp(int Op) {
        this.Op = Op;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public String getStart() {
        return start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getNombrePrivilegio() {
        return NombrePrivilegio;
    }

    public void setNombrePrivilegio(String NombrePrivilegio) {
        this.NombrePrivilegio = NombrePrivilegio;
    }

    public String getEstadoo() {
        return Estadoo;
    }

    public void setEstadoo(String Estadoo) {
        this.Estadoo = Estadoo;
    }

    public String getFecha() {
        return Fecha;
    }

    public void setFecha(String Fecha) {
        this.Fecha = Fecha;
    }
    
}
