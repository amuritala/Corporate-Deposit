
package com.techstack.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProdAccrualFee-Modify-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="ProdAccrualFee-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="Accrual-Fee-Details" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LIQINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQPRNCHNG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISCACCRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRMET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="METAMEND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPONCAUT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDDTINP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RULFEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FEETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRFREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STPASSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNENTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ProdAccrualFee-Modify-IO-Type", propOrder = {
    "accrualFeeDetails"
})
public class ProdAccrualFeeModifyIOType {

    @XmlElement(name = "Accrual-Fee-Details", required = true)
    protected List<ProdAccrualFeeModifyIOType.AccrualFeeDetails> accrualFeeDetails;

    /**
     * Gets the value of the accrualFeeDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accrualFeeDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccrualFeeDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdAccrualFeeModifyIOType.AccrualFeeDetails }
     * 
     * 
     * @return
     *     The value of the accrualFeeDetails property.
     */
    public List<ProdAccrualFeeModifyIOType.AccrualFeeDetails> getAccrualFeeDetails() {
        if (accrualFeeDetails == null) {
            accrualFeeDetails = new ArrayList<>();
        }
        return this.accrualFeeDetails;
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
     *         <element name="LIQINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQPRNCHNG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISCACCRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRMET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="METAMEND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPONCAUT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDDTINP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RULFEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FEETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRFREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STPASSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNENTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "liqint",
        "liqprnchng",
        "discaccrapp",
        "accrreqd",
        "accrmet",
        "metamend",
        "componcaut",
        "autref",
        "basisamt",
        "enddtinp",
        "rulfee",
        "feetyp",
        "accrfreq",
        "freqval",
        "comp",
        "stpassn",
        "compnentdesc"
    })
    public static class AccrualFeeDetails {

        @XmlElement(name = "LIQINT")
        protected String liqint;
        @XmlElement(name = "LIQPRNCHNG")
        protected String liqprnchng;
        @XmlElement(name = "DISCACCRAPP")
        protected String discaccrapp;
        @XmlElement(name = "ACCRREQD")
        protected String accrreqd;
        @XmlElement(name = "ACCRMET")
        protected String accrmet;
        @XmlElement(name = "METAMEND")
        protected String metamend;
        @XmlElement(name = "COMPONCAUT")
        protected String componcaut;
        @XmlElement(name = "AUTREF")
        protected String autref;
        @XmlElement(name = "BASISAMT")
        protected String basisamt;
        @XmlElement(name = "ENDDTINP")
        protected String enddtinp;
        @XmlElement(name = "RULFEE")
        protected String rulfee;
        @XmlElement(name = "FEETYP")
        protected String feetyp;
        @XmlElement(name = "ACCRFREQ")
        protected String accrfreq;
        @XmlElement(name = "FREQVAL")
        protected BigDecimal freqval;
        @XmlElement(name = "COMP")
        protected String comp;
        @XmlElement(name = "STPASSN")
        protected String stpassn;
        @XmlElement(name = "COMPNENTDESC")
        protected String compnentdesc;

        /**
         * Gets the value of the liqint property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQINT() {
            return liqint;
        }

        /**
         * Sets the value of the liqint property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQINT(String value) {
            this.liqint = value;
        }

        /**
         * Gets the value of the liqprnchng property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQPRNCHNG() {
            return liqprnchng;
        }

        /**
         * Sets the value of the liqprnchng property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQPRNCHNG(String value) {
            this.liqprnchng = value;
        }

        /**
         * Gets the value of the discaccrapp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISCACCRAPP() {
            return discaccrapp;
        }

        /**
         * Sets the value of the discaccrapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISCACCRAPP(String value) {
            this.discaccrapp = value;
        }

        /**
         * Gets the value of the accrreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRREQD() {
            return accrreqd;
        }

        /**
         * Sets the value of the accrreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRREQD(String value) {
            this.accrreqd = value;
        }

        /**
         * Gets the value of the accrmet property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRMET() {
            return accrmet;
        }

        /**
         * Sets the value of the accrmet property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRMET(String value) {
            this.accrmet = value;
        }

        /**
         * Gets the value of the metamend property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMETAMEND() {
            return metamend;
        }

        /**
         * Sets the value of the metamend property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMETAMEND(String value) {
            this.metamend = value;
        }

        /**
         * Gets the value of the componcaut property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONCAUT() {
            return componcaut;
        }

        /**
         * Sets the value of the componcaut property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONCAUT(String value) {
            this.componcaut = value;
        }

        /**
         * Gets the value of the autref property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTREF() {
            return autref;
        }

        /**
         * Sets the value of the autref property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTREF(String value) {
            this.autref = value;
        }

        /**
         * Gets the value of the basisamt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASISAMT() {
            return basisamt;
        }

        /**
         * Sets the value of the basisamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASISAMT(String value) {
            this.basisamt = value;
        }

        /**
         * Gets the value of the enddtinp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDDTINP() {
            return enddtinp;
        }

        /**
         * Sets the value of the enddtinp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDDTINP(String value) {
            this.enddtinp = value;
        }

        /**
         * Gets the value of the rulfee property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRULFEE() {
            return rulfee;
        }

        /**
         * Sets the value of the rulfee property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRULFEE(String value) {
            this.rulfee = value;
        }

        /**
         * Gets the value of the feetyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFEETYP() {
            return feetyp;
        }

        /**
         * Sets the value of the feetyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFEETYP(String value) {
            this.feetyp = value;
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
         * Gets the value of the freqval property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFREQVAL() {
            return freqval;
        }

        /**
         * Sets the value of the freqval property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFREQVAL(BigDecimal value) {
            this.freqval = value;
        }

        /**
         * Gets the value of the comp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMP() {
            return comp;
        }

        /**
         * Sets the value of the comp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMP(String value) {
            this.comp = value;
        }

        /**
         * Gets the value of the stpassn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTPASSN() {
            return stpassn;
        }

        /**
         * Sets the value of the stpassn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTPASSN(String value) {
            this.stpassn = value;
        }

        /**
         * Gets the value of the compnentdesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNENTDESC() {
            return compnentdesc;
        }

        /**
         * Sets the value of the compnentdesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNENTDESC(String value) {
            this.compnentdesc = value;
        }

    }

}
