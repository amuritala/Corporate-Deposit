
package com.techstack.corebanking.stub;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProductCharges-Modify-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="ProductCharges-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="Charge-Details" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DFLTWAIV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALLWRULAMND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMNDAFTRASSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALWAMTAMND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMNDAFTRAPPLN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STPASSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADVCHRG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="EVNTASSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVNTAPPLN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVNTLIQDN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BASISAMNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COLLECT_LCADV_CHARGES_IN_BILLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COLLLCCHGSILLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ProductCharges-Modify-IO-Type", propOrder = {
    "chargeDetails"
})
public class ProductChargesModifyIOType {

    @XmlElement(name = "Charge-Details", required = true)
    protected List<ProductChargesModifyIOType.ChargeDetails> chargeDetails;

    /**
     * Gets the value of the chargeDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductChargesModifyIOType.ChargeDetails }
     * 
     * 
     * @return
     *     The value of the chargeDetails property.
     */
    public List<ProductChargesModifyIOType.ChargeDetails> getChargeDetails() {
        if (chargeDetails == null) {
            chargeDetails = new ArrayList<>();
        }
        return this.chargeDetails;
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
     *         <element name="CHGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DFLTWAIV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALLWRULAMND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMNDAFTRASSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALWAMTAMND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMNDAFTRAPPLN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STPASSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADVCHRG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="EVNTASSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVNTAPPLN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVNTLIQDN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BASISAMNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COLLECT_LCADV_CHARGES_IN_BILLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COLLLCCHGSILLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "chgtype",
        "setlccy",
        "dfltwaiv",
        "allwrulamnd",
        "amndaftrassn",
        "alwamtamnd",
        "amndaftrappln",
        "stpassn",
        "advchrg",
        "disaccrappl",
        "rule",
        "compnt",
        "evntassn",
        "evntappln",
        "evntliqdn",
        "basisamnttag",
        "accrreqd",
        "collectlcadvchargesinbills",
        "colllcchgsills"
    })
    public static class ChargeDetails {

        @XmlElement(name = "CHGTYPE")
        protected String chgtype;
        @XmlElement(name = "SETLCCY")
        protected String setlccy;
        @XmlElement(name = "DFLTWAIV")
        protected String dfltwaiv;
        @XmlElement(name = "ALLWRULAMND")
        protected String allwrulamnd;
        @XmlElement(name = "AMNDAFTRASSN")
        protected String amndaftrassn;
        @XmlElement(name = "ALWAMTAMND")
        protected String alwamtamnd;
        @XmlElement(name = "AMNDAFTRAPPLN")
        protected String amndaftrappln;
        @XmlElement(name = "STPASSN")
        protected String stpassn;
        @XmlElement(name = "ADVCHRG")
        protected String advchrg;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "RULE")
        protected String rule;
        @XmlElement(name = "COMPNT", required = true)
        protected String compnt;
        @XmlElement(name = "EVNTASSN")
        protected String evntassn;
        @XmlElement(name = "EVNTAPPLN")
        protected String evntappln;
        @XmlElement(name = "EVNTLIQDN")
        protected String evntliqdn;
        @XmlElement(name = "BASISAMNTTAG")
        protected String basisamnttag;
        @XmlElement(name = "ACCRREQD")
        protected String accrreqd;
        @XmlElement(name = "COLLECT_LCADV_CHARGES_IN_BILLS")
        protected String collectlcadvchargesinbills;
        @XmlElement(name = "COLLLCCHGSILLS")
        protected String colllcchgsills;

        /**
         * Gets the value of the chgtype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGTYPE() {
            return chgtype;
        }

        /**
         * Sets the value of the chgtype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGTYPE(String value) {
            this.chgtype = value;
        }

        /**
         * Gets the value of the setlccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETLCCY() {
            return setlccy;
        }

        /**
         * Sets the value of the setlccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETLCCY(String value) {
            this.setlccy = value;
        }

        /**
         * Gets the value of the dfltwaiv property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDFLTWAIV() {
            return dfltwaiv;
        }

        /**
         * Sets the value of the dfltwaiv property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDFLTWAIV(String value) {
            this.dfltwaiv = value;
        }

        /**
         * Gets the value of the allwrulamnd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALLWRULAMND() {
            return allwrulamnd;
        }

        /**
         * Sets the value of the allwrulamnd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALLWRULAMND(String value) {
            this.allwrulamnd = value;
        }

        /**
         * Gets the value of the amndaftrassn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMNDAFTRASSN() {
            return amndaftrassn;
        }

        /**
         * Sets the value of the amndaftrassn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMNDAFTRASSN(String value) {
            this.amndaftrassn = value;
        }

        /**
         * Gets the value of the alwamtamnd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALWAMTAMND() {
            return alwamtamnd;
        }

        /**
         * Sets the value of the alwamtamnd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALWAMTAMND(String value) {
            this.alwamtamnd = value;
        }

        /**
         * Gets the value of the amndaftrappln property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMNDAFTRAPPLN() {
            return amndaftrappln;
        }

        /**
         * Sets the value of the amndaftrappln property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMNDAFTRAPPLN(String value) {
            this.amndaftrappln = value;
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
         * Gets the value of the advchrg property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADVCHRG() {
            return advchrg;
        }

        /**
         * Sets the value of the advchrg property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADVCHRG(String value) {
            this.advchrg = value;
        }

        /**
         * Gets the value of the disaccrappl property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISACCRAPPL() {
            return disaccrappl;
        }

        /**
         * Sets the value of the disaccrappl property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISACCRAPPL(String value) {
            this.disaccrappl = value;
        }

        /**
         * Gets the value of the rule property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRULE() {
            return rule;
        }

        /**
         * Sets the value of the rule property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRULE(String value) {
            this.rule = value;
        }

        /**
         * Gets the value of the compnt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNT() {
            return compnt;
        }

        /**
         * Sets the value of the compnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNT(String value) {
            this.compnt = value;
        }

        /**
         * Gets the value of the evntassn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNTASSN() {
            return evntassn;
        }

        /**
         * Sets the value of the evntassn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNTASSN(String value) {
            this.evntassn = value;
        }

        /**
         * Gets the value of the evntappln property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNTAPPLN() {
            return evntappln;
        }

        /**
         * Sets the value of the evntappln property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNTAPPLN(String value) {
            this.evntappln = value;
        }

        /**
         * Gets the value of the evntliqdn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNTLIQDN() {
            return evntliqdn;
        }

        /**
         * Sets the value of the evntliqdn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNTLIQDN(String value) {
            this.evntliqdn = value;
        }

        /**
         * Gets the value of the basisamnttag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASISAMNTTAG() {
            return basisamnttag;
        }

        /**
         * Sets the value of the basisamnttag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASISAMNTTAG(String value) {
            this.basisamnttag = value;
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
         * Gets the value of the collectlcadvchargesinbills property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOLLECTLCADVCHARGESINBILLS() {
            return collectlcadvchargesinbills;
        }

        /**
         * Sets the value of the collectlcadvchargesinbills property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOLLECTLCADVCHARGESINBILLS(String value) {
            this.collectlcadvchargesinbills = value;
        }

        /**
         * Gets the value of the colllcchgsills property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOLLLCCHGSILLS() {
            return colllcchgsills;
        }

        /**
         * Sets the value of the colllcchgsills property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOLLLCCHGSILLS(String value) {
            this.colllcchgsills = value;
        }

    }

}
