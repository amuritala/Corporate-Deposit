
package com.techstack.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TxnChgDtls-Modify-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="TxnChgDtls-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Charge-Association" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="CREATESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charge-Application" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="TGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHRGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQDIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charge-Liquidation" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHRGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIQDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "TxnChgDtls-Modify-IO-Type", propOrder = {
    "latevnseqno",
    "conrefno",
    "chargeAssociation",
    "chargeApplication",
    "chargeLiquidation"
})
public class TxnChgDtlsModifyIOType {

    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "Charge-Association", required = true)
    protected List<TxnChgDtlsModifyIOType.ChargeAssociation> chargeAssociation;
    @XmlElement(name = "Charge-Application", required = true)
    protected List<TxnChgDtlsModifyIOType.ChargeApplication> chargeApplication;
    @XmlElement(name = "Charge-Liquidation", required = true)
    protected List<TxnChgDtlsModifyIOType.ChargeLiquidation> chargeLiquidation;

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
     * {@link TxnChgDtlsModifyIOType.ChargeAssociation }
     * 
     * 
     * @return
     *     The value of the chargeAssociation property.
     */
    public List<TxnChgDtlsModifyIOType.ChargeAssociation> getChargeAssociation() {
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
     * {@link TxnChgDtlsModifyIOType.ChargeApplication }
     * 
     * 
     * @return
     *     The value of the chargeApplication property.
     */
    public List<TxnChgDtlsModifyIOType.ChargeApplication> getChargeApplication() {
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
     * {@link TxnChgDtlsModifyIOType.ChargeLiquidation }
     * 
     * 
     * @return
     *     The value of the chargeLiquidation property.
     */
    public List<TxnChgDtlsModifyIOType.ChargeLiquidation> getChargeLiquidation() {
        if (chargeLiquidation == null) {
            chargeLiquidation = new ArrayList<>();
        }
        return this.chargeLiquidation;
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
     *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="TGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHRGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQDIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compnt",
        "tgccy",
        "tgamt",
        "chrgccy",
        "chrgamt",
        "disaccrappl",
        "waiver",
        "liqdind",
        "arapflag"
    })
    public static class ChargeApplication {

        @XmlElement(name = "COMPNT", required = true)
        protected String compnt;
        @XmlElement(name = "TGCCY")
        protected String tgccy;
        @XmlElement(name = "TGAMT")
        protected BigDecimal tgamt;
        @XmlElement(name = "CHRGCCY")
        protected String chrgccy;
        @XmlElement(name = "CHRGAMT")
        protected BigDecimal chrgamt;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "LIQDIND")
        protected String liqdind;
        @XmlElement(name = "ARAPFLAG")
        protected String arapflag;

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
         * Gets the value of the tgccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTGCCY() {
            return tgccy;
        }

        /**
         * Sets the value of the tgccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTGCCY(String value) {
            this.tgccy = value;
        }

        /**
         * Gets the value of the tgamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTGAMT() {
            return tgamt;
        }

        /**
         * Sets the value of the tgamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTGAMT(BigDecimal value) {
            this.tgamt = value;
        }

        /**
         * Gets the value of the chrgccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHRGCCY() {
            return chrgccy;
        }

        /**
         * Sets the value of the chrgccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHRGCCY(String value) {
            this.chrgccy = value;
        }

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
         * Gets the value of the liqdind property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQDIND() {
            return liqdind;
        }

        /**
         * Sets the value of the liqdind property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQDIND(String value) {
            this.liqdind = value;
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
     *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="CREATESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compnt",
        "createsn",
        "rule",
        "waiver",
        "disaccrappl",
        "accrreqd",
        "desc",
        "arapflag"
    })
    public static class ChargeAssociation {

        @XmlElement(name = "COMPNT", required = true)
        protected String compnt;
        @XmlElement(name = "CREATESN")
        protected BigDecimal createsn;
        @XmlElement(name = "RULE")
        protected String rule;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "ACCRREQD")
        protected String accrreqd;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "ARAPFLAG")
        protected String arapflag;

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
         * Gets the value of the createsn property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCREATESN() {
            return createsn;
        }

        /**
         * Sets the value of the createsn property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCREATESN(BigDecimal value) {
            this.createsn = value;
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

        /**
         * Gets the value of the desc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESC() {
            return desc;
        }

        /**
         * Sets the value of the desc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESC(String value) {
            this.desc = value;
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
     *         <element name="CHRGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIQDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "chrgccy",
        "chrgamt",
        "liqdstat",
        "arapflag"
    })
    public static class ChargeLiquidation {

        @XmlElement(name = "CHRGCCY")
        protected String chrgccy;
        @XmlElement(name = "CHRGAMT")
        protected BigDecimal chrgamt;
        @XmlElement(name = "LIQDSTAT")
        protected String liqdstat;
        @XmlElement(name = "ARAPFLAG")
        protected String arapflag;

        /**
         * Gets the value of the chrgccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHRGCCY() {
            return chrgccy;
        }

        /**
         * Sets the value of the chrgccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHRGCCY(String value) {
            this.chrgccy = value;
        }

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
         * Gets the value of the liqdstat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQDSTAT() {
            return liqdstat;
        }

        /**
         * Sets the value of the liqdstat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQDSTAT(String value) {
            this.liqdstat = value;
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

}
