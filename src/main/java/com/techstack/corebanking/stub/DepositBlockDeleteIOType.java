
package com.techstack.corebanking.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DepositBlock-Delete-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="DepositBlock-Delete-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="DEP_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DepositBlock-Delete-IO-Type", propOrder = {
    "depref"
})
public class DepositBlockDeleteIOType {

    @XmlElement(name = "DEP_REF")
    protected String depref;

    /**
     * Gets the value of the depref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDEPREF() {
        return depref;
    }

    /**
     * Sets the value of the depref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDEPREF(String value) {
        this.depref = value;
    }

}
