
package com.techstack.corebanking.stub;

import java.math.BigDecimal;
import java.math.BigInteger;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for INTBASType14 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="INTBASType14">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="INTCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLOIFROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RATETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RATEUSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MARGIN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ROLSTENOR" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "INTBASType14", propOrder = {
    "intcomp",
    "rolloifrom",
    "ratetype",
    "rateuscd",
    "intrate",
    "intbasis",
    "ratecd",
    "spread",
    "margin",
    "amt",
    "rolstenor"
})
public class INTBASType14 {

    @XmlElement(name = "INTCOMP")
    protected String intcomp;
    @XmlElement(name = "ROLLOIFROM")
    protected String rolloifrom;
    @XmlElement(name = "RATETYPE")
    protected String ratetype;
    @XmlElement(name = "RATEUSCD")
    protected String rateuscd;
    @XmlElement(name = "INTRATE")
    protected BigDecimal intrate;
    @XmlElement(name = "INTBASIS")
    protected BigInteger intbasis;
    @XmlElement(name = "RATECD")
    protected String ratecd;
    @XmlElement(name = "SPREAD")
    protected BigDecimal spread;
    @XmlElement(name = "MARGIN")
    protected BigInteger margin;
    @XmlElement(name = "AMT")
    protected BigDecimal amt;
    @XmlElement(name = "ROLSTENOR")
    protected BigInteger rolstenor;

    /**
     * Gets the value of the intcomp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTCOMP() {
        return intcomp;
    }

    /**
     * Sets the value of the intcomp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTCOMP(String value) {
        this.intcomp = value;
    }

    /**
     * Gets the value of the rolloifrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOIFROM() {
        return rolloifrom;
    }

    /**
     * Sets the value of the rolloifrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOIFROM(String value) {
        this.rolloifrom = value;
    }

    /**
     * Gets the value of the ratetype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATETYPE() {
        return ratetype;
    }

    /**
     * Sets the value of the ratetype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATETYPE(String value) {
        this.ratetype = value;
    }

    /**
     * Gets the value of the rateuscd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATEUSCD() {
        return rateuscd;
    }

    /**
     * Sets the value of the rateuscd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATEUSCD(String value) {
        this.rateuscd = value;
    }

    /**
     * Gets the value of the intrate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINTRATE() {
        return intrate;
    }

    /**
     * Sets the value of the intrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINTRATE(BigDecimal value) {
        this.intrate = value;
    }

    /**
     * Gets the value of the intbasis property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getINTBASIS() {
        return intbasis;
    }

    /**
     * Sets the value of the intbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setINTBASIS(BigInteger value) {
        this.intbasis = value;
    }

    /**
     * Gets the value of the ratecd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATECD() {
        return ratecd;
    }

    /**
     * Sets the value of the ratecd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATECD(String value) {
        this.ratecd = value;
    }

    /**
     * Gets the value of the spread property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSPREAD() {
        return spread;
    }

    /**
     * Sets the value of the spread property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSPREAD(BigDecimal value) {
        this.spread = value;
    }

    /**
     * Gets the value of the margin property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getMARGIN() {
        return margin;
    }

    /**
     * Sets the value of the margin property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setMARGIN(BigInteger value) {
        this.margin = value;
    }

    /**
     * Gets the value of the amt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMT() {
        return amt;
    }

    /**
     * Sets the value of the amt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMT(BigDecimal value) {
        this.amt = value;
    }

    /**
     * Gets the value of the rolstenor property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getROLSTENOR() {
        return rolstenor;
    }

    /**
     * Sets the value of the rolstenor property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setROLSTENOR(BigInteger value) {
        this.rolstenor = value;
    }

}
