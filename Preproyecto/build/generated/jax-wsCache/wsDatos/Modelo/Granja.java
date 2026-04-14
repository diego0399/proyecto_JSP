
package Modelo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para granja complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="granja"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="adultas" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="cargadas" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="enfermas" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="fallecidas" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="hembras" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="horras" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="machos" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="noProduciendo" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="novillos" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="terneros" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="total" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="totalProduciendo" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "granja", propOrder = {
    "adultas",
    "cargadas",
    "enfermas",
    "fallecidas",
    "hembras",
    "horras",
    "machos",
    "noProduciendo",
    "novillos",
    "terneros",
    "total",
    "totalProduciendo"
})
public class Granja {

    protected int adultas;
    protected int cargadas;
    protected int enfermas;
    protected int fallecidas;
    protected int hembras;
    protected int horras;
    protected int machos;
    protected int noProduciendo;
    protected int novillos;
    protected int terneros;
    protected int total;
    protected int totalProduciendo;

    /**
     * Obtiene el valor de la propiedad adultas.
     * 
     */
    public int getAdultas() {
        return adultas;
    }

    /**
     * Define el valor de la propiedad adultas.
     * 
     */
    public void setAdultas(int value) {
        this.adultas = value;
    }

    /**
     * Obtiene el valor de la propiedad cargadas.
     * 
     */
    public int getCargadas() {
        return cargadas;
    }

    /**
     * Define el valor de la propiedad cargadas.
     * 
     */
    public void setCargadas(int value) {
        this.cargadas = value;
    }

    /**
     * Obtiene el valor de la propiedad enfermas.
     * 
     */
    public int getEnfermas() {
        return enfermas;
    }

    /**
     * Define el valor de la propiedad enfermas.
     * 
     */
    public void setEnfermas(int value) {
        this.enfermas = value;
    }

    /**
     * Obtiene el valor de la propiedad fallecidas.
     * 
     */
    public int getFallecidas() {
        return fallecidas;
    }

    /**
     * Define el valor de la propiedad fallecidas.
     * 
     */
    public void setFallecidas(int value) {
        this.fallecidas = value;
    }

    /**
     * Obtiene el valor de la propiedad hembras.
     * 
     */
    public int getHembras() {
        return hembras;
    }

    /**
     * Define el valor de la propiedad hembras.
     * 
     */
    public void setHembras(int value) {
        this.hembras = value;
    }

    /**
     * Obtiene el valor de la propiedad horras.
     * 
     */
    public int getHorras() {
        return horras;
    }

    /**
     * Define el valor de la propiedad horras.
     * 
     */
    public void setHorras(int value) {
        this.horras = value;
    }

    /**
     * Obtiene el valor de la propiedad machos.
     * 
     */
    public int getMachos() {
        return machos;
    }

    /**
     * Define el valor de la propiedad machos.
     * 
     */
    public void setMachos(int value) {
        this.machos = value;
    }

    /**
     * Obtiene el valor de la propiedad noProduciendo.
     * 
     */
    public int getNoProduciendo() {
        return noProduciendo;
    }

    /**
     * Define el valor de la propiedad noProduciendo.
     * 
     */
    public void setNoProduciendo(int value) {
        this.noProduciendo = value;
    }

    /**
     * Obtiene el valor de la propiedad novillos.
     * 
     */
    public int getNovillos() {
        return novillos;
    }

    /**
     * Define el valor de la propiedad novillos.
     * 
     */
    public void setNovillos(int value) {
        this.novillos = value;
    }

    /**
     * Obtiene el valor de la propiedad terneros.
     * 
     */
    public int getTerneros() {
        return terneros;
    }

    /**
     * Define el valor de la propiedad terneros.
     * 
     */
    public void setTerneros(int value) {
        this.terneros = value;
    }

    /**
     * Obtiene el valor de la propiedad total.
     * 
     */
    public int getTotal() {
        return total;
    }

    /**
     * Define el valor de la propiedad total.
     * 
     */
    public void setTotal(int value) {
        this.total = value;
    }

    /**
     * Obtiene el valor de la propiedad totalProduciendo.
     * 
     */
    public int getTotalProduciendo() {
        return totalProduciendo;
    }

    /**
     * Define el valor de la propiedad totalProduciendo.
     * 
     */
    public void setTotalProduciendo(int value) {
        this.totalProduciendo = value;
    }

}
