
package Modelo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para animal complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="animal"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="cantidadproducida" type="{http://www.w3.org/2001/XMLSchema}double"/&gt;
 *         &lt;element name="codMadre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="codigo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="descripcionComida" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="descripcionEnfermedad" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="descripcionGestacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="embarazos" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="estado" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="estadogestacion" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="estadoo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="fecha" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="fechanacimiento" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="gestacion" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="horra" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="idCat" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="idProduccion" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="idcomida" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="idestado" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="idganado" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="iduser" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="login" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="nombreCat" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="pesodesaco" type="{http://www.w3.org/2001/XMLSchema}double"/&gt;
 *         &lt;element name="salud" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="sexo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="tiempo" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "animal", propOrder = {
    "cantidadproducida",
    "codMadre",
    "codigo",
    "descripcionComida",
    "descripcionEnfermedad",
    "descripcionGestacion",
    "embarazos",
    "estado",
    "estadogestacion",
    "estadoo",
    "fecha",
    "fechanacimiento",
    "gestacion",
    "horra",
    "idCat",
    "idProduccion",
    "idcomida",
    "idestado",
    "idganado",
    "iduser",
    "login",
    "nombreCat",
    "pesodesaco",
    "salud",
    "sexo",
    "tiempo"
})
public class Animal {

    protected double cantidadproducida;
    protected String codMadre;
    protected String codigo;
    protected String descripcionComida;
    protected String descripcionEnfermedad;
    protected String descripcionGestacion;
    protected int embarazos;
    protected int estado;
    protected boolean estadogestacion;
    protected String estadoo;
    protected String fecha;
    protected String fechanacimiento;
    protected int gestacion;
    protected boolean horra;
    protected int idCat;
    protected int idProduccion;
    protected int idcomida;
    protected int idestado;
    protected int idganado;
    protected int iduser;
    protected String login;
    protected String nombreCat;
    protected double pesodesaco;
    protected boolean salud;
    protected String sexo;
    protected int tiempo;

    /**
     * Obtiene el valor de la propiedad cantidadproducida.
     * 
     */
    public double getCantidadproducida() {
        return cantidadproducida;
    }

    /**
     * Define el valor de la propiedad cantidadproducida.
     * 
     */
    public void setCantidadproducida(double value) {
        this.cantidadproducida = value;
    }

    /**
     * Obtiene el valor de la propiedad codMadre.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodMadre() {
        return codMadre;
    }

    /**
     * Define el valor de la propiedad codMadre.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodMadre(String value) {
        this.codMadre = value;
    }

    /**
     * Obtiene el valor de la propiedad codigo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Define el valor de la propiedad codigo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigo(String value) {
        this.codigo = value;
    }

    /**
     * Obtiene el valor de la propiedad descripcionComida.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionComida() {
        return descripcionComida;
    }

    /**
     * Define el valor de la propiedad descripcionComida.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcionComida(String value) {
        this.descripcionComida = value;
    }

    /**
     * Obtiene el valor de la propiedad descripcionEnfermedad.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionEnfermedad() {
        return descripcionEnfermedad;
    }

    /**
     * Define el valor de la propiedad descripcionEnfermedad.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcionEnfermedad(String value) {
        this.descripcionEnfermedad = value;
    }

    /**
     * Obtiene el valor de la propiedad descripcionGestacion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionGestacion() {
        return descripcionGestacion;
    }

    /**
     * Define el valor de la propiedad descripcionGestacion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcionGestacion(String value) {
        this.descripcionGestacion = value;
    }

    /**
     * Obtiene el valor de la propiedad embarazos.
     * 
     */
    public int getEmbarazos() {
        return embarazos;
    }

    /**
     * Define el valor de la propiedad embarazos.
     * 
     */
    public void setEmbarazos(int value) {
        this.embarazos = value;
    }

    /**
     * Obtiene el valor de la propiedad estado.
     * 
     */
    public int getEstado() {
        return estado;
    }

    /**
     * Define el valor de la propiedad estado.
     * 
     */
    public void setEstado(int value) {
        this.estado = value;
    }

    /**
     * Obtiene el valor de la propiedad estadogestacion.
     * 
     */
    public boolean isEstadogestacion() {
        return estadogestacion;
    }

    /**
     * Define el valor de la propiedad estadogestacion.
     * 
     */
    public void setEstadogestacion(boolean value) {
        this.estadogestacion = value;
    }

    /**
     * Obtiene el valor de la propiedad estadoo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstadoo() {
        return estadoo;
    }

    /**
     * Define el valor de la propiedad estadoo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstadoo(String value) {
        this.estadoo = value;
    }

    /**
     * Obtiene el valor de la propiedad fecha.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Define el valor de la propiedad fecha.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFecha(String value) {
        this.fecha = value;
    }

    /**
     * Obtiene el valor de la propiedad fechanacimiento.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechanacimiento() {
        return fechanacimiento;
    }

    /**
     * Define el valor de la propiedad fechanacimiento.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechanacimiento(String value) {
        this.fechanacimiento = value;
    }

    /**
     * Obtiene el valor de la propiedad gestacion.
     * 
     */
    public int getGestacion() {
        return gestacion;
    }

    /**
     * Define el valor de la propiedad gestacion.
     * 
     */
    public void setGestacion(int value) {
        this.gestacion = value;
    }

    /**
     * Obtiene el valor de la propiedad horra.
     * 
     */
    public boolean isHorra() {
        return horra;
    }

    /**
     * Define el valor de la propiedad horra.
     * 
     */
    public void setHorra(boolean value) {
        this.horra = value;
    }

    /**
     * Obtiene el valor de la propiedad idCat.
     * 
     */
    public int getIdCat() {
        return idCat;
    }

    /**
     * Define el valor de la propiedad idCat.
     * 
     */
    public void setIdCat(int value) {
        this.idCat = value;
    }

    /**
     * Obtiene el valor de la propiedad idProduccion.
     * 
     */
    public int getIdProduccion() {
        return idProduccion;
    }

    /**
     * Define el valor de la propiedad idProduccion.
     * 
     */
    public void setIdProduccion(int value) {
        this.idProduccion = value;
    }

    /**
     * Obtiene el valor de la propiedad idcomida.
     * 
     */
    public int getIdcomida() {
        return idcomida;
    }

    /**
     * Define el valor de la propiedad idcomida.
     * 
     */
    public void setIdcomida(int value) {
        this.idcomida = value;
    }

    /**
     * Obtiene el valor de la propiedad idestado.
     * 
     */
    public int getIdestado() {
        return idestado;
    }

    /**
     * Define el valor de la propiedad idestado.
     * 
     */
    public void setIdestado(int value) {
        this.idestado = value;
    }

    /**
     * Obtiene el valor de la propiedad idganado.
     * 
     */
    public int getIdganado() {
        return idganado;
    }

    /**
     * Define el valor de la propiedad idganado.
     * 
     */
    public void setIdganado(int value) {
        this.idganado = value;
    }

    /**
     * Obtiene el valor de la propiedad iduser.
     * 
     */
    public int getIduser() {
        return iduser;
    }

    /**
     * Define el valor de la propiedad iduser.
     * 
     */
    public void setIduser(int value) {
        this.iduser = value;
    }

    /**
     * Obtiene el valor de la propiedad login.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLogin() {
        return login;
    }

    /**
     * Define el valor de la propiedad login.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLogin(String value) {
        this.login = value;
    }

    /**
     * Obtiene el valor de la propiedad nombreCat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreCat() {
        return nombreCat;
    }

    /**
     * Define el valor de la propiedad nombreCat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreCat(String value) {
        this.nombreCat = value;
    }

    /**
     * Obtiene el valor de la propiedad pesodesaco.
     * 
     */
    public double getPesodesaco() {
        return pesodesaco;
    }

    /**
     * Define el valor de la propiedad pesodesaco.
     * 
     */
    public void setPesodesaco(double value) {
        this.pesodesaco = value;
    }

    /**
     * Obtiene el valor de la propiedad salud.
     * 
     */
    public boolean isSalud() {
        return salud;
    }

    /**
     * Define el valor de la propiedad salud.
     * 
     */
    public void setSalud(boolean value) {
        this.salud = value;
    }

    /**
     * Obtiene el valor de la propiedad sexo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSexo() {
        return sexo;
    }

    /**
     * Define el valor de la propiedad sexo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSexo(String value) {
        this.sexo = value;
    }

    /**
     * Obtiene el valor de la propiedad tiempo.
     * 
     */
    public int getTiempo() {
        return tiempo;
    }

    /**
     * Define el valor de la propiedad tiempo.
     * 
     */
    public void setTiempo(int value) {
        this.tiempo = value;
    }

}
