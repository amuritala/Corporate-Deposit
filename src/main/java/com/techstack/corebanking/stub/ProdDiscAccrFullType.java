
package com.techstack.corebanking.stub;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProdDiscAccr-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="ProdDiscAccr-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLASDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLSDFLT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Disc-Accr-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DISCACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRFREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PREPAYTBDTREAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACQTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ccy-Preferences" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CCYCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="CCYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DENOMDCNTMET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DENOMMETHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ProdDiscAccr-Full-Type", propOrder = {
    "clascd",
    "clasdesc",
    "clsdflt",
    "discAccrDetails",
    "ccyPreferences"
})
public class ProdDiscAccrFullType {

    @XmlElement(name = "CLASCD")
    protected String clascd;
    @XmlElement(name = "CLASDESC")
    protected String clasdesc;
    @XmlElement(name = "CLSDFLT")
    protected String clsdflt;
    @XmlElement(name = "Disc-Accr-Details")
    protected ProdDiscAccrFullType.DiscAccrDetails discAccrDetails;
    @XmlElement(name = "Ccy-Preferences")
    protected List<ProdDiscAccrFullType.CcyPreferences> ccyPreferences;

    /**
     * Gets the value of the clascd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASCD() {
        return clascd;
    }

    /**
     * Sets the value of the clascd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASCD(String value) {
        this.clascd = value;
    }

    /**
     * Gets the value of the clasdesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASDESC() {
        return clasdesc;
    }

    /**
     * Sets the value of the clasdesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASDESC(String value) {
        this.clasdesc = value;
    }

    /**
     * Gets the value of the clsdflt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLSDFLT() {
        return clsdflt;
    }

    /**
     * Sets the value of the clsdflt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLSDFLT(String value) {
        this.clsdflt = value;
    }

    /**
     * Gets the value of the discAccrDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ProdDiscAccrFullType.DiscAccrDetails }
     *     
     */
    public ProdDiscAccrFullType.DiscAccrDetails getDiscAccrDetails() {
        return discAccrDetails;
    }

    /**
     * Sets the value of the discAccrDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdDiscAccrFullType.DiscAccrDetails }
     *     
     */
    public void setDiscAccrDetails(ProdDiscAccrFullType.DiscAccrDetails value) {
        this.discAccrDetails = value;
    }

    /**
     * Gets the value of the ccyPreferences property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ccyPreferences property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCcyPreferences().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdDiscAccrFullType.CcyPreferences }
     * 
     * 
     * @return
     *     The value of the ccyPreferences property.
     */
    public List<ProdDiscAccrFullType.CcyPreferences> getCcyPreferences() {
        if (ccyPreferences == null) {
            ccyPreferences = new ArrayList<>();
        }
        return this.ccyPreferences;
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
     *         <element name="CCYCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="CCYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DENOMDCNTMET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DENOMMETHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "ccycode",
        "ccyname",
        "denomdcntmet",
        "denommethod"
    })
    public static class CcyPreferences {

        @XmlElement(name = "CCYCODE", required = true)
        protected String ccycode;
        @XmlElement(name = "CCYNAME")
        protected String ccyname;
        @XmlElement(name = "DENOMDCNTMET")
        protected String denomdcntmet;
        @XmlElement(name = "DENOMMETHOD")
        protected String denommethod;

        /**
         * Gets the value of the ccycode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYCODE() {
            return ccycode;
        }

        /**
         * Sets the value of the ccycode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYCODE(String value) {
            this.ccycode = value;
        }

        /**
         * Gets the value of the ccyname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYNAME() {
            return ccyname;
        }

        /**
         * Sets the value of the ccyname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYNAME(String value) {
            this.ccyname = value;
        }

        /**
         * Gets the value of the denomdcntmet property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDENOMDCNTMET() {
            return denomdcntmet;
        }

        /**
         * Sets the value of the denomdcntmet property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDENOMDCNTMET(String value) {
            this.denomdcntmet = value;
        }

        /**
         * Gets the value of the denommethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDENOMMETHOD() {
            return denommethod;
        }

        /**
         * Sets the value of the denommethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDENOMMETHOD(String value) {
            this.denommethod = value;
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
     *         <element name="DISCACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRFREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PREPAYTBDTREAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACQTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "discaccrreqd",
        "accrfreq",
        "prepaytbdtreat",
        "acqtyp"
    })
    public static class DiscAccrDetails {

        @XmlElement(name = "DISCACCRREQD")
        protected String discaccrreqd;
        @XmlElement(name = "ACCRFREQ")
        protected String accrfreq;
        @XmlElement(name = "PREPAYTBDTREAT")
        protected String prepaytbdtreat;
        @XmlElement(name = "ACQTYP")
        protected String acqtyp;

        /**
         * Gets the value of the discaccrreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISCACCRREQD() {
            return discaccrreqd;
        }

        /**
         * Sets the value of the discaccrreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISCACCRREQD(String value) {
            this.discaccrreqd = value;
        }

        /**
         * Gets the value of the accrfreq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRFREQ() {
            return accrfreq;
        }

        /**
         * Sets the value of the accrfreq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRFREQ(String value) {
            this.accrfreq = value;
        }

        /**
         * Gets the value of the prepaytbdtreat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPREPAYTBDTREAT() {
            return prepaytbdtreat;
        }

        /**
         * Sets the value of the prepaytbdtreat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPREPAYTBDTREAT(String value) {
            this.prepaytbdtreat = value;
        }

        /**
         * Gets the value of the acqtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACQTYP() {
            return acqtyp;
        }

        /**
         * Sets the value of the acqtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACQTYP(String value) {
            this.acqtyp = value;
        }

    }

}
