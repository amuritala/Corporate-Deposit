
package com.techstack.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TxnChgDtls-Create-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="TxnChgDtls-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Charge-Association" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charge-Application" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charge-Liquidation" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cftbs-External-Pricing" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="External-Charge" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHARGE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGE_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHG_SL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "TxnChgDtls-Create-IO-Type", propOrder = {
    "latevnseqno",
    "conrefno",
    "chargeAssociation",
    "chargeApplication",
    "chargeLiquidation",
    "cftbsExternalPricing",
    "externalCharge"
})
public class TxnChgDtlsCreateIOType {

    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "Charge-Association")
    protected List<TxnChgDtlsCreateIOType.ChargeAssociation> chargeAssociation;
    @XmlElement(name = "Charge-Application")
    protected List<TxnChgDtlsCreateIOType.ChargeApplication> chargeApplication;
    @XmlElement(name = "Charge-Liquidation")
    protected List<TxnChgDtlsCreateIOType.ChargeLiquidation> chargeLiquidation;
    @XmlElement(name = "Cftbs-External-Pricing")
    protected List<TxnChgDtlsCreateIOType.CftbsExternalPricing> cftbsExternalPricing;
    @XmlElement(name = "External-Charge")
    protected List<TxnChgDtlsCreateIOType.ExternalCharge> externalCharge;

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
     * Gets the value of the chargeAssociation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeAssociation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeAssociation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnChgDtlsCreateIOType.ChargeAssociation }
     * 
     * 
     * @return
     *     The value of the chargeAssociation property.
     */
    public List<TxnChgDtlsCreateIOType.ChargeAssociation> getChargeAssociation() {
        if (chargeAssociation == null) {
            chargeAssociation = new ArrayList<>();
        }
        return this.chargeAssociation;
    }

    /**
     * Gets the value of the chargeApplication property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeApplication property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeApplication().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnChgDtlsCreateIOType.ChargeApplication }
     * 
     * 
     * @return
     *     The value of the chargeApplication property.
     */
    public List<TxnChgDtlsCreateIOType.ChargeApplication> getChargeApplication() {
        if (chargeApplication == null) {
            chargeApplication = new ArrayList<>();
        }
        return this.chargeApplication;
    }

    /**
     * Gets the value of the chargeLiquidation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeLiquidation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeLiquidation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnChgDtlsCreateIOType.ChargeLiquidation }
     * 
     * 
     * @return
     *     The value of the chargeLiquidation property.
     */
    public List<TxnChgDtlsCreateIOType.ChargeLiquidation> getChargeLiquidation() {
        if (chargeLiquidation == null) {
            chargeLiquidation = new ArrayList<>();
        }
        return this.chargeLiquidation;
    }

    /**
     * Gets the value of the cftbsExternalPricing property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cftbsExternalPricing property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCftbsExternalPricing().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnChgDtlsCreateIOType.CftbsExternalPricing }
     * 
     * 
     * @return
     *     The value of the cftbsExternalPricing property.
     */
    public List<TxnChgDtlsCreateIOType.CftbsExternalPricing> getCftbsExternalPricing() {
        if (cftbsExternalPricing == null) {
            cftbsExternalPricing = new ArrayList<>();
        }
        return this.cftbsExternalPricing;
    }

    /**
     * Gets the value of the externalCharge property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the externalCharge property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getExternalCharge().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnChgDtlsCreateIOType.ExternalCharge }
     * 
     * 
     * @return
     *     The value of the externalCharge property.
     */
    public List<TxnChgDtlsCreateIOType.ExternalCharge> getExternalCharge() {
        if (externalCharge == null) {
            externalCharge = new ArrayList<>();
        }
        return this.externalCharge;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class CftbsExternalPricing {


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
     *         <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "chrgamt",
        "disaccrappl",
        "waiver",
        "arapflag"
    })
    public static class ChargeApplication {

        @XmlElement(name = "CHRGAMT")
        protected BigDecimal chrgamt;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "ARAPFLAG")
        protected String arapflag;

        /**
         * Gets the value of the chrgamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHRGAMT() {
            return chrgamt;
        }

        /**
         * Sets the value of the chrgamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHRGAMT(BigDecimal value) {
            this.chrgamt = value;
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
         * Gets the value of the waiver property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVER() {
            return waiver;
        }

        /**
         * Sets the value of the waiver property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVER(String value) {
            this.waiver = value;
        }

        /**
         * Gets the value of the arapflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getARAPFLAG() {
            return arapflag;
        }

        /**
         * Sets the value of the arapflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setARAPFLAG(String value) {
            this.arapflag = value;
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
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "waiver",
        "disaccrappl",
        "accrreqd"
    })
    public static class ChargeAssociation {

        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "ACCRREQD")
        protected String accrreqd;

        /**
         * Gets the value of the waiver property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVER() {
            return waiver;
        }

        /**
         * Sets the value of the waiver property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVER(String value) {
            this.waiver = value;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class ChargeLiquidation {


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
     *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHARGE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGE_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHG_SL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "branch",
        "chargeamount",
        "chargeccy",
        "chargecode",
        "chargedesc",
        "chgsl",
        "contractrefno",
        "pickupesn"
    })
    public static class ExternalCharge {

        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "CHARGE_AMOUNT")
        protected BigDecimal chargeamount;
        @XmlElement(name = "CHARGE_CCY")
        protected String chargeccy;
        @XmlElement(name = "CHARGE_CODE")
        protected String chargecode;
        @XmlElement(name = "CHARGE_DESC")
        protected String chargedesc;
        @XmlElement(name = "CHG_SL")
        protected String chgsl;
        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "PICKUP_ESN")
        protected BigDecimal pickupesn;

        /**
         * Gets the value of the branch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANCH() {
            return branch;
        }

        /**
         * Sets the value of the branch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANCH(String value) {
            this.branch = value;
        }

        /**
         * Gets the value of the chargeamount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHARGEAMOUNT() {
            return chargeamount;
        }

        /**
         * Sets the value of the chargeamount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHARGEAMOUNT(BigDecimal value) {
            this.chargeamount = value;
        }

        /**
         * Gets the value of the chargeccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGECCY() {
            return chargeccy;
        }

        /**
         * Sets the value of the chargeccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGECCY(String value) {
            this.chargeccy = value;
        }

        /**
         * Gets the value of the chargecode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGECODE() {
            return chargecode;
        }

        /**
         * Sets the value of the chargecode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGECODE(String value) {
            this.chargecode = value;
        }

        /**
         * Gets the value of the chargedesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGEDESC() {
            return chargedesc;
        }

        /**
         * Sets the value of the chargedesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGEDESC(String value) {
            this.chargedesc = value;
        }

        /**
         * Gets the value of the chgsl property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGSL() {
            return chgsl;
        }

        /**
         * Sets the value of the chgsl property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGSL(String value) {
            this.chgsl = value;
        }

        /**
         * Gets the value of the contractrefno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTREFNO() {
            return contractrefno;
        }

        /**
         * Sets the value of the contractrefno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTREFNO(String value) {
            this.contractrefno = value;
        }

        /**
         * Gets the value of the pickupesn property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPICKUPESN() {
            return pickupesn;
        }

        /**
         * Sets the value of the pickupesn property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPICKUPESN(BigDecimal value) {
            this.pickupesn = value;
        }

    }

}
