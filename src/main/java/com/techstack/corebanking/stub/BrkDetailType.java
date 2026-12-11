
package com.techstack.corebanking.stub;

import java.math.BigDecimal;
import java.math.BigInteger;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BrkDetailType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="BrkDetailType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="BOOKCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BKMTHD" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="BOOKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LIQSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BrkDetailType", propOrder = {
    "bookccy",
    "bkmthd",
    "bookamt",
    "liqstat",
    "lrefno"
})
public class BrkDetailType {

    @XmlElement(name = "BOOKCCY")
    protected String bookccy;
    @XmlElement(name = "BKMTHD")
    protected BigInteger bkmthd;
    @XmlElement(name = "BOOKAMT")
    protected BigDecimal bookamt;
    @XmlElement(name = "LIQSTAT")
    protected String liqstat;
    @XmlElement(name = "LREFNO")
    protected String lrefno;

    /**
     * Gets the value of the bookccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBOOKCCY() {
        return bookccy;
    }

    /**
     * Sets the value of the bookccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBOOKCCY(String value) {
        this.bookccy = value;
    }

    /**
     * Gets the value of the bkmthd property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getBKMTHD() {
        return bkmthd;
    }

    /**
     * Sets the value of the bkmthd property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setBKMTHD(BigInteger value) {
        this.bkmthd = value;
    }

    /**
     * Gets the value of the bookamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBOOKAMT() {
        return bookamt;
    }

    /**
     * Sets the value of the bookamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBOOKAMT(BigDecimal value) {
        this.bookamt = value;
    }

    /**
     * Gets the value of the liqstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQSTAT() {
        return liqstat;
    }

    /**
     * Sets the value of the liqstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQSTAT(String value) {
        this.liqstat = value;
    }

    /**
     * Gets the value of the lrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLREFNO() {
        return lrefno;
    }

    /**
     * Sets the value of the lrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLREFNO(String value) {
        this.lrefno = value;
    }

}
