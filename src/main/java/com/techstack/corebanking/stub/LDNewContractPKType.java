
package com.techstack.corebanking.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LD-NewContract-PK-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="LD-NewContract-PK-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="XrefType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FccrefType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LD-NewContract-PK-Type", propOrder = {
    "xrefType",
    "fccrefType"
})
public class LDNewContractPKType {

    @XmlElement(name = "XrefType")
    protected String xrefType;
    @XmlElement(name = "FccrefType")
    protected String fccrefType;

    /**
     * Gets the value of the xrefType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXrefType() {
        return xrefType;
    }

    /**
     * Sets the value of the xrefType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXrefType(String value) {
        this.xrefType = value;
    }

    /**
     * Gets the value of the fccrefType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFccrefType() {
        return fccrefType;
    }

    /**
     * Sets the value of the fccrefType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFccrefType(String value) {
        this.fccrefType = value;
    }

}
