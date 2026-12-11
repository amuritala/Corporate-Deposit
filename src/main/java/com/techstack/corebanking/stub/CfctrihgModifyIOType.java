
package com.techstack.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Cfctrihg-Modify-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="Cfctrihg-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Intrest-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="NEGATIVE_INTEREST_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPREAD_ADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_FIXING_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_FIXING_DATE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_RATE_COMPOUNDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OBSERVATION_SHIFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Cfctrihg-Modify-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "intrestDetails"
})
public class CfctrihgModifyIOType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Intrest-Details")
    protected List<CfctrihgModifyIOType.IntrestDetails> intrestDetails;

    /**
     * Gets the value of the conrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNO() {
        return conrefno;
    }

    /**
     * Sets the value of the conrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNO(String value) {
        this.conrefno = value;
    }

    /**
     * Gets the value of the latevnseqno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATEVNSEQNO() {
        return latevnseqno;
    }

    /**
     * Sets the value of the latevnseqno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATEVNSEQNO(BigDecimal value) {
        this.latevnseqno = value;
    }

    /**
     * Gets the value of the intrestDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the intrestDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIntrestDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CfctrihgModifyIOType.IntrestDetails }
     * 
     * 
     * @return
     *     The value of the intrestDetails property.
     */
    public List<CfctrihgModifyIOType.IntrestDetails> getIntrestDetails() {
        if (intrestDetails == null) {
            intrestDetails = new ArrayList<>();
        }
        return this.intrestDetails;
    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="NEGATIVE_INTEREST_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPREAD_ADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_FIXING_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_FIXING_DATE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_RATE_COMPOUNDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OBSERVATION_SHIFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "negativeinterestallowed",
        "spreadadj",
        "ratefixingdays",
        "ratefixingdatemovement",
        "rfrratecompounding",
        "observationshift"
    })
    public static class IntrestDetails {

        @XmlElement(name = "NEGATIVE_INTEREST_ALLOWED")
        protected String negativeinterestallowed;
        @XmlElement(name = "SPREAD_ADJ")
        protected BigDecimal spreadadj;
        @XmlElement(name = "RATE_FIXING_DAYS")
        protected BigDecimal ratefixingdays;
        @XmlElement(name = "RATE_FIXING_DATE_MOVEMENT")
        protected String ratefixingdatemovement;
        @XmlElement(name = "RFR_RATE_COMPOUNDING")
        protected String rfrratecompounding;
        @XmlElement(name = "OBSERVATION_SHIFT")
        protected String observationshift;

        /**
         * Gets the value of the negativeinterestallowed property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGATIVEINTERESTALLOWED() {
            return negativeinterestallowed;
        }

        /**
         * Sets the value of the negativeinterestallowed property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGATIVEINTERESTALLOWED(String value) {
            this.negativeinterestallowed = value;
        }

        /**
         * Gets the value of the spreadadj property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPREADADJ() {
            return spreadadj;
        }

        /**
         * Sets the value of the spreadadj property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPREADADJ(BigDecimal value) {
            this.spreadadj = value;
        }

        /**
         * Gets the value of the ratefixingdays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATEFIXINGDAYS() {
            return ratefixingdays;
        }

        /**
         * Sets the value of the ratefixingdays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATEFIXINGDAYS(BigDecimal value) {
            this.ratefixingdays = value;
        }

        /**
         * Gets the value of the ratefixingdatemovement property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEFIXINGDATEMOVEMENT() {
            return ratefixingdatemovement;
        }

        /**
         * Sets the value of the ratefixingdatemovement property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEFIXINGDATEMOVEMENT(String value) {
            this.ratefixingdatemovement = value;
        }

        /**
         * Gets the value of the rfrratecompounding property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRRATECOMPOUNDING() {
            return rfrratecompounding;
        }

        /**
         * Sets the value of the rfrratecompounding property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRRATECOMPOUNDING(String value) {
            this.rfrratecompounding = value;
        }

        /**
         * Gets the value of the observationshift property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOBSERVATIONSHIFT() {
            return observationshift;
        }

        /**
         * Sets the value of the observationshift property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOBSERVATIONSHIFT(String value) {
            this.observationshift = value;
        }

    }

}
