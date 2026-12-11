
package com.techstack.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Authorization-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="Authorization-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EVENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="INPUTBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BTNMSGGEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CNPRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMTFIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="VDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MATDAT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="INTRATEAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAINCOMPRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Cstbs-Contract-Ovd" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PARAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ONLAUTHID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OVRIDE_AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONFIRMED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cstbs-Contract-Change-Log" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OLDDISPVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEWDISPVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Authorization-Full-Type", propOrder = {
    "esn",
    "eventdt",
    "inputby",
    "btnmsggen",
    "contrefno",
    "esno",
    "cnprty",
    "accccy",
    "amtfin",
    "vdate",
    "matdat",
    "intrateamt",
    "maincomprate",
    "cstbsContractOvd",
    "cstbsContractChangeLog"
})
public class AuthorizationFullType {

    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "EVENTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar eventdt;
    @XmlElement(name = "INPUTBY")
    protected String inputby;
    @XmlElement(name = "BTNMSGGEN")
    protected String btnmsggen;
    @XmlElement(name = "CONTREFNO")
    protected String contrefno;
    @XmlElement(name = "ESNO")
    protected BigDecimal esno;
    @XmlElement(name = "CNPRTY")
    protected String cnprty;
    @XmlElement(name = "ACC_CCY")
    protected String accccy;
    @XmlElement(name = "AMTFIN")
    protected BigDecimal amtfin;
    @XmlElement(name = "VDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar vdate;
    @XmlElement(name = "MATDAT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdat;
    @XmlElement(name = "INTRATEAMT")
    protected String intrateamt;
    @XmlElement(name = "MAINCOMPRATE")
    protected BigDecimal maincomprate;
    @XmlElement(name = "Cstbs-Contract-Ovd")
    protected List<AuthorizationFullType.CstbsContractOvd> cstbsContractOvd;
    @XmlElement(name = "Cstbs-Contract-Change-Log")
    protected List<AuthorizationFullType.CstbsContractChangeLog> cstbsContractChangeLog;

    /**
     * Gets the value of the esn property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getESN() {
        return esn;
    }

    /**
     * Sets the value of the esn property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setESN(BigDecimal value) {
        this.esn = value;
    }

    /**
     * Gets the value of the eventdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEVENTDT() {
        return eventdt;
    }

    /**
     * Sets the value of the eventdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEVENTDT(XMLGregorianCalendar value) {
        this.eventdt = value;
    }

    /**
     * Gets the value of the inputby property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINPUTBY() {
        return inputby;
    }

    /**
     * Sets the value of the inputby property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINPUTBY(String value) {
        this.inputby = value;
    }

    /**
     * Gets the value of the btnmsggen property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBTNMSGGEN() {
        return btnmsggen;
    }

    /**
     * Sets the value of the btnmsggen property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBTNMSGGEN(String value) {
        this.btnmsggen = value;
    }

    /**
     * Gets the value of the contrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTREFNO() {
        return contrefno;
    }

    /**
     * Sets the value of the contrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTREFNO(String value) {
        this.contrefno = value;
    }

    /**
     * Gets the value of the esno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getESNO() {
        return esno;
    }

    /**
     * Sets the value of the esno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setESNO(BigDecimal value) {
        this.esno = value;
    }

    /**
     * Gets the value of the cnprty property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCNPRTY() {
        return cnprty;
    }

    /**
     * Sets the value of the cnprty property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCNPRTY(String value) {
        this.cnprty = value;
    }

    /**
     * Gets the value of the accccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCCCY() {
        return accccy;
    }

    /**
     * Sets the value of the accccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCCCY(String value) {
        this.accccy = value;
    }

    /**
     * Gets the value of the amtfin property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTFIN() {
        return amtfin;
    }

    /**
     * Sets the value of the amtfin property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTFIN(BigDecimal value) {
        this.amtfin = value;
    }

    /**
     * Gets the value of the vdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVDATE() {
        return vdate;
    }

    /**
     * Sets the value of the vdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVDATE(XMLGregorianCalendar value) {
        this.vdate = value;
    }

    /**
     * Gets the value of the matdat property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMATDAT() {
        return matdat;
    }

    /**
     * Sets the value of the matdat property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMATDAT(XMLGregorianCalendar value) {
        this.matdat = value;
    }

    /**
     * Gets the value of the intrateamt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTRATEAMT() {
        return intrateamt;
    }

    /**
     * Sets the value of the intrateamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTRATEAMT(String value) {
        this.intrateamt = value;
    }

    /**
     * Gets the value of the maincomprate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAINCOMPRATE() {
        return maincomprate;
    }

    /**
     * Sets the value of the maincomprate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAINCOMPRATE(BigDecimal value) {
        this.maincomprate = value;
    }

    /**
     * Gets the value of the cstbsContractOvd property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cstbsContractOvd property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCstbsContractOvd().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthorizationFullType.CstbsContractOvd }
     * 
     * 
     * @return
     *     The value of the cstbsContractOvd property.
     */
    public List<AuthorizationFullType.CstbsContractOvd> getCstbsContractOvd() {
        if (cstbsContractOvd == null) {
            cstbsContractOvd = new ArrayList<>();
        }
        return this.cstbsContractOvd;
    }

    /**
     * Gets the value of the cstbsContractChangeLog property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cstbsContractChangeLog property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCstbsContractChangeLog().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthorizationFullType.CstbsContractChangeLog }
     * 
     * 
     * @return
     *     The value of the cstbsContractChangeLog property.
     */
    public List<AuthorizationFullType.CstbsContractChangeLog> getCstbsContractChangeLog() {
        if (cstbsContractChangeLog == null) {
            cstbsContractChangeLog = new ArrayList<>();
        }
        return this.cstbsContractChangeLog;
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
     *         <element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OLDDISPVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEWDISPVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "flddesc",
        "olddispval",
        "newdispval"
    })
    public static class CstbsContractChangeLog {

        @XmlElement(name = "FLDDESC")
        protected String flddesc;
        @XmlElement(name = "OLDDISPVAL")
        protected String olddispval;
        @XmlElement(name = "NEWDISPVAL")
        protected String newdispval;

        /**
         * Gets the value of the flddesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDDESC() {
            return flddesc;
        }

        /**
         * Sets the value of the flddesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDDESC(String value) {
            this.flddesc = value;
        }

        /**
         * Gets the value of the olddispval property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOLDDISPVAL() {
            return olddispval;
        }

        /**
         * Sets the value of the olddispval property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOLDDISPVAL(String value) {
            this.olddispval = value;
        }

        /**
         * Gets the value of the newdispval property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEWDISPVAL() {
            return newdispval;
        }

        /**
         * Sets the value of the newdispval property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEWDISPVAL(String value) {
            this.newdispval = value;
        }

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
     *         <element name="PARAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ONLAUTHID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OVRIDE_AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONFIRMED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "param",
        "onlauthid",
        "remarks",
        "authby",
        "authdate",
        "ovrideauthstat",
        "ovdstatus",
        "confirmed",
        "ovdremarks"
    })
    public static class CstbsContractOvd {

        @XmlElement(name = "PARAM")
        protected String param;
        @XmlElement(name = "ONLAUTHID")
        protected String onlauthid;
        @XmlElement(name = "REMARKS")
        protected String remarks;
        @XmlElement(name = "AUTHBY")
        protected String authby;
        @XmlElement(name = "AUTHDATE")
        protected String authdate;
        @XmlElement(name = "OVRIDE_AUTHSTAT")
        protected String ovrideauthstat;
        @XmlElement(name = "OVDSTATUS")
        protected String ovdstatus;
        @XmlElement(name = "CONFIRMED")
        protected String confirmed;
        @XmlElement(name = "OVDREMARKS")
        protected String ovdremarks;

        /**
         * Gets the value of the param property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARAM() {
            return param;
        }

        /**
         * Sets the value of the param property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARAM(String value) {
            this.param = value;
        }

        /**
         * Gets the value of the onlauthid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getONLAUTHID() {
            return onlauthid;
        }

        /**
         * Sets the value of the onlauthid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setONLAUTHID(String value) {
            this.onlauthid = value;
        }

        /**
         * Gets the value of the remarks property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARKS() {
            return remarks;
        }

        /**
         * Sets the value of the remarks property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARKS(String value) {
            this.remarks = value;
        }

        /**
         * Gets the value of the authby property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTHBY() {
            return authby;
        }

        /**
         * Sets the value of the authby property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTHBY(String value) {
            this.authby = value;
        }

        /**
         * Gets the value of the authdate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTHDATE() {
            return authdate;
        }

        /**
         * Sets the value of the authdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTHDATE(String value) {
            this.authdate = value;
        }

        /**
         * Gets the value of the ovrideauthstat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOVRIDEAUTHSTAT() {
            return ovrideauthstat;
        }

        /**
         * Sets the value of the ovrideauthstat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOVRIDEAUTHSTAT(String value) {
            this.ovrideauthstat = value;
        }

        /**
         * Gets the value of the ovdstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOVDSTATUS() {
            return ovdstatus;
        }

        /**
         * Sets the value of the ovdstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOVDSTATUS(String value) {
            this.ovdstatus = value;
        }

        /**
         * Gets the value of the confirmed property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONFIRMED() {
            return confirmed;
        }

        /**
         * Sets the value of the confirmed property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONFIRMED(String value) {
            this.confirmed = value;
        }

        /**
         * Gets the value of the ovdremarks property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOVDREMARKS() {
            return ovdremarks;
        }

        /**
         * Sets the value of the ovdremarks property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOVDREMARKS(String value) {
            this.ovdremarks = value;
        }

    }

}
