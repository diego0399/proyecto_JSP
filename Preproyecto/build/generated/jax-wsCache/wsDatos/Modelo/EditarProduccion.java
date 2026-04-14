
package Modelo;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para EditarProduccion complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="EditarProduccion"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="idProduccion" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="CantidadProducida" type="{http://www.w3.org/2001/XMLSchema}double"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EditarProduccion", propOrder = {
    "idProduccion",
    "cantidadProducida"
})
public class EditarProduccion {

    protected Integer idProduccion;
    @XmlElement(name = "CantidadProducida")
    protected double cantidadProducida;

    /**
     * Obtiene el valor de la propiedad idProduccion.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getIdProduccion() {
        return idProduccion;
    }

    /**
     * Define el valor de la propiedad idProduccion.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setIdProduccion(Integer value) {
        this.idProduccion = value;
    }

    /**
     * Obtiene el valor de la propiedad cantidadProducida.
     * 
     */
    public double getCantidadProducida() {
        return cantidadProducida;
    }

    /**
     * Define el valor de la propiedad cantidadProducida.
     * 
     */
    public void setCantidadProducida(double value) {
        this.cantidadProducida = value;
    }

}
