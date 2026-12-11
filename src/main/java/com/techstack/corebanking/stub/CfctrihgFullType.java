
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
 * <p>Java class for Cfctrihg-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="Cfctrihg-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Intrest-View" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACQUIRDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCREQUIRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRUALCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PENALTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHOWINMASTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAXRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RESETTENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MINRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BORROW_LEND_IND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATECALCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LEVELNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BULKAMTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DEPOSITASRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOUNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISACCRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DENOMINATORBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BASIS366" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOINTPERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MINSPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXSPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CHNGDRNGAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTCALC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Int-External-Pricing" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Intrest-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACRDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACRREQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACQRCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PENATYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHOWNINMASTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAXRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MINRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RESTTENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BORROWLENDID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RTCALCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTMARG" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LEVELNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BULKAMTFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DEPOSITRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOUNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATCDUSGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISCACCAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DENOMITORBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BASIS366" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOINTPRE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MINSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHANGEDURAMND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVNTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEGATIVE_INTEREST_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EFFECTIVE_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXT_PRICING_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_BASE_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_INT_PROFIT_ROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LASTRECENT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LASTRESET_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LOCKOUT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LOCKOUT_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RFR_LOOKBACK_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LOOKBACK_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RFR_MARG_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RFR_PAYMENTDELAY_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_PAYMENTDELAY_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RFR_PLAIN_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_SPREAD_ADJ_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPREAD_ADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_FIXING_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_FIXING_DATE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_RATE_COMPOUNDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_RATE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_RATE_COMPOUNDING_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_RATE_COMP_ROUND_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OBSERVATION_SHIFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMP_CALENDAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FINANCIAL_CENTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DELAY_USE_CD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Cfctrihg-Full-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "intrestView",
    "intExternalPricing",
    "intrestDetails"
})
public class CfctrihgFullType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Intrest-View")
    protected List<CfctrihgFullType.IntrestView> intrestView;
    @XmlElement(name = "Int-External-Pricing")
    protected List<CfctrihgFullType.IntExternalPricing> intExternalPricing;
    @XmlElement(name = "Intrest-Details")
    protected List<CfctrihgFullType.IntrestDetails> intrestDetails;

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
     * Gets the value of the intrestView property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the intrestView property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIntrestView().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CfctrihgFullType.IntrestView }
     * 
     * 
     * @return
     *     The value of the intrestView property.
     */
    public List<CfctrihgFullType.IntrestView> getIntrestView() {
        if (intrestView == null) {
            intrestView = new ArrayList<>();
        }
        return this.intrestView;
    }

    /**
     * Gets the value of the intExternalPricing property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the intExternalPricing property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIntExternalPricing().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CfctrihgFullType.IntExternalPricing }
     * 
     * 
     * @return
     *     The value of the intExternalPricing property.
     */
    public List<CfctrihgFullType.IntExternalPricing> getIntExternalPricing() {
        if (intExternalPricing == null) {
            intExternalPricing = new ArrayList<>();
        }
        return this.intExternalPricing;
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
     * {@link CfctrihgFullType.IntrestDetails }
     * 
     * 
     * @return
     *     The value of the intrestDetails property.
     */
    public List<CfctrihgFullType.IntrestDetails> getIntrestDetails() {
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
     *         <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "component",
        "intspread",
        "rate",
        "ratecode"
    })
    public static class IntExternalPricing {

        @XmlElement(name = "COMPONENT")
        protected String component;
        @XmlElement(name = "INT_SPREAD")
        protected BigDecimal intspread;
        @XmlElement(name = "RATE")
        protected BigDecimal rate;
        @XmlElement(name = "RATE_CODE")
        protected String ratecode;

        /**
         * Gets the value of the component property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENT() {
            return component;
        }

        /**
         * Sets the value of the component property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENT(String value) {
            this.component = value;
        }

        /**
         * Gets the value of the intspread property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINTSPREAD() {
            return intspread;
        }

        /**
         * Sets the value of the intspread property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINTSPREAD(BigDecimal value) {
            this.intspread = value;
        }

        /**
         * Gets the value of the rate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATE() {
            return rate;
        }

        /**
         * Sets the value of the rate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATE(BigDecimal value) {
            this.rate = value;
        }

        /**
         * Gets the value of the ratecode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECODE() {
            return ratecode;
        }

        /**
         * Sets the value of the ratecode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECODE(String value) {
            this.ratecode = value;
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
     *         <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACRDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACRREQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACQRCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PENATYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHOWNINMASTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAXRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MINRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RESTTENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BORROWLENDID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RTCALCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTMARG" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LEVELNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BULKAMTFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DEPOSITRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOUNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATCDUSGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISCACCAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DENOMITORBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BASIS366" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOINTPRE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MINSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHANGEDURAMND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVNTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEGATIVE_INTEREST_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EFFECTIVE_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXT_PRICING_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_BASE_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_INT_PROFIT_ROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LASTRECENT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LASTRESET_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LOCKOUT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LOCKOUT_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RFR_LOOKBACK_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LOOKBACK_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RFR_MARG_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RFR_PAYMENTDELAY_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_PAYMENTDELAY_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RFR_PLAIN_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_SPREAD_ADJ_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPREAD_ADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_FIXING_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_FIXING_DATE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_RATE_COMPOUNDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_RATE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_RATE_COMPOUNDING_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_RATE_COMP_ROUND_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OBSERVATION_SHIFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMP_CALENDAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FINANCIAL_CENTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DELAY_USE_CD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "intbasis",
        "rate",
        "ratecd",
        "spread",
        "status",
        "acrdamt",
        "waiver",
        "acrreqrd",
        "acqrccy",
        "rtyp",
        "penatytyp",
        "showninmaster",
        "maxrt",
        "minrt",
        "resttenor",
        "borrowlendid",
        "rtcalctyp",
        "custmarg",
        "levelno",
        "bulkamtflg",
        "depositrtcd",
        "nounit",
        "nounits",
        "ratcdusge",
        "discaccapp",
        "denomitorbasis",
        "basis366",
        "nointpre",
        "minsprd",
        "maxsprd",
        "component",
        "amt",
        "changeduramnd",
        "ccy",
        "evnt",
        "evntdesc",
        "compdesc",
        "negativeinterestallowed",
        "effectiverate",
        "extpricingreqd",
        "rfrbasecompmeth",
        "rfrcomponent",
        "rfrintprofitrollover",
        "rfrlastrecentmethod",
        "rfrlastresetmethod",
        "rfrlockoutmethod",
        "rfrlockoutmethoddays",
        "rfrlookbackmethod",
        "rfrlookbackmethoddays",
        "rfrmargcompmeth",
        "rfrmethod",
        "rfrmethoddays",
        "rfrpaymentdelaymethod",
        "rfrpaymentdelaymethoddays",
        "rfrplainmethod",
        "rfrspreadadjcompmeth",
        "spreadadj",
        "ratefixingdays",
        "ratefixingdatemovement",
        "rfrratecompounding",
        "rfrratetype",
        "rfrratecompoundingmethod",
        "rfrratecomproundunit",
        "observationshift",
        "compcalendar",
        "financialcenter",
        "paymentdelayusecd"
    })
    public static class IntrestDetails {

        @XmlElement(name = "INTBASIS")
        protected BigDecimal intbasis;
        @XmlElement(name = "RATE")
        protected BigDecimal rate;
        @XmlElement(name = "RATECD")
        protected String ratecd;
        @XmlElement(name = "SPREAD")
        protected BigDecimal spread;
        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "ACRDAMT")
        protected BigDecimal acrdamt;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "ACRREQRD")
        protected String acrreqrd;
        @XmlElement(name = "ACQRCCY")
        protected String acqrccy;
        @XmlElement(name = "RTYP")
        protected String rtyp;
        @XmlElement(name = "PENATYTYP")
        protected String penatytyp;
        @XmlElement(name = "SHOWNINMASTER")
        protected String showninmaster;
        @XmlElement(name = "MAXRT")
        protected BigDecimal maxrt;
        @XmlElement(name = "MINRT")
        protected BigDecimal minrt;
        @XmlElement(name = "RESTTENOR")
        protected BigDecimal resttenor;
        @XmlElement(name = "BORROWLENDID")
        protected String borrowlendid;
        @XmlElement(name = "RTCALCTYP")
        protected String rtcalctyp;
        @XmlElement(name = "CUSTMARG")
        protected BigDecimal custmarg;
        @XmlElement(name = "LEVELNO")
        protected BigDecimal levelno;
        @XmlElement(name = "BULKAMTFLG")
        protected String bulkamtflg;
        @XmlElement(name = "DEPOSITRTCD")
        protected String depositrtcd;
        @XmlElement(name = "NOUNIT")
        protected String nounit;
        @XmlElement(name = "NOUNITS")
        protected BigDecimal nounits;
        @XmlElement(name = "RATCDUSGE")
        protected String ratcdusge;
        @XmlElement(name = "DISCACCAPP")
        protected String discaccapp;
        @XmlElement(name = "DENOMITORBASIS")
        protected String denomitorbasis;
        @XmlElement(name = "BASIS366")
        protected String basis366;
        @XmlElement(name = "NOINTPRE")
        protected BigDecimal nointpre;
        @XmlElement(name = "MINSPRD")
        protected BigDecimal minsprd;
        @XmlElement(name = "MAXSPRD")
        protected BigDecimal maxsprd;
        @XmlElement(name = "COMPONENT")
        protected String component;
        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "CHANGEDURAMND")
        protected String changeduramnd;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "EVNT")
        protected String evnt;
        @XmlElement(name = "EVNTDESC")
        protected String evntdesc;
        @XmlElement(name = "COMPDESC")
        protected String compdesc;
        @XmlElement(name = "NEGATIVE_INTEREST_ALLOWED")
        protected String negativeinterestallowed;
        @XmlElement(name = "EFFECTIVE_RATE")
        protected BigDecimal effectiverate;
        @XmlElement(name = "EXT_PRICING_REQD")
        protected String extpricingreqd;
        @XmlElement(name = "RFR_BASE_COMP_METH")
        protected String rfrbasecompmeth;
        @XmlElement(name = "RFR_COMPONENT")
        protected String rfrcomponent;
        @XmlElement(name = "RFR_INT_PROFIT_ROLLOVER")
        protected String rfrintprofitrollover;
        @XmlElement(name = "RFR_LASTRECENT_METHOD")
        protected String rfrlastrecentmethod;
        @XmlElement(name = "RFR_LASTRESET_METHOD")
        protected String rfrlastresetmethod;
        @XmlElement(name = "RFR_LOCKOUT_METHOD")
        protected String rfrlockoutmethod;
        @XmlElement(name = "RFR_LOCKOUT_METHOD_DAYS")
        protected BigDecimal rfrlockoutmethoddays;
        @XmlElement(name = "RFR_LOOKBACK_METHOD")
        protected String rfrlookbackmethod;
        @XmlElement(name = "RFR_LOOKBACK_METHOD_DAYS")
        protected BigDecimal rfrlookbackmethoddays;
        @XmlElement(name = "RFR_MARG_COMP_METH")
        protected String rfrmargcompmeth;
        @XmlElement(name = "RFR_METHOD")
        protected String rfrmethod;
        @XmlElement(name = "RFR_METHOD_DAYS")
        protected BigDecimal rfrmethoddays;
        @XmlElement(name = "RFR_PAYMENTDELAY_METHOD")
        protected String rfrpaymentdelaymethod;
        @XmlElement(name = "RFR_PAYMENTDELAY_METHOD_DAYS")
        protected BigDecimal rfrpaymentdelaymethoddays;
        @XmlElement(name = "RFR_PLAIN_METHOD")
        protected String rfrplainmethod;
        @XmlElement(name = "RFR_SPREAD_ADJ_COMP_METH")
        protected String rfrspreadadjcompmeth;
        @XmlElement(name = "SPREAD_ADJ")
        protected BigDecimal spreadadj;
        @XmlElement(name = "RATE_FIXING_DAYS")
        protected BigDecimal ratefixingdays;
        @XmlElement(name = "RATE_FIXING_DATE_MOVEMENT")
        protected String ratefixingdatemovement;
        @XmlElement(name = "RFR_RATE_COMPOUNDING")
        protected String rfrratecompounding;
        @XmlElement(name = "RFR_RATE_TYPE")
        protected String rfrratetype;
        @XmlElement(name = "RFR_RATE_COMPOUNDING_METHOD")
        protected String rfrratecompoundingmethod;
        @XmlElement(name = "RFR_RATE_COMP_ROUND_UNIT")
        protected BigDecimal rfrratecomproundunit;
        @XmlElement(name = "OBSERVATION_SHIFT")
        protected String observationshift;
        @XmlElement(name = "COMP_CALENDAR")
        protected String compcalendar;
        @XmlElement(name = "FINANCIAL_CENTER")
        protected String financialcenter;
        @XmlElement(name = "PAYMENT_DELAY_USE_CD")
        protected String paymentdelayusecd;

        /**
         * Gets the value of the intbasis property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINTBASIS() {
            return intbasis;
        }

        /**
         * Sets the value of the intbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINTBASIS(BigDecimal value) {
            this.intbasis = value;
        }

        /**
         * Gets the value of the rate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATE() {
            return rate;
        }

        /**
         * Sets the value of the rate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATE(BigDecimal value) {
            this.rate = value;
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
         * Gets the value of the status property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATUS() {
            return status;
        }

        /**
         * Sets the value of the status property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATUS(String value) {
            this.status = value;
        }

        /**
         * Gets the value of the acrdamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACRDAMT() {
            return acrdamt;
        }

        /**
         * Sets the value of the acrdamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACRDAMT(BigDecimal value) {
            this.acrdamt = value;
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
         * Gets the value of the acrreqrd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACRREQRD() {
            return acrreqrd;
        }

        /**
         * Sets the value of the acrreqrd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACRREQRD(String value) {
            this.acrreqrd = value;
        }

        /**
         * Gets the value of the acqrccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACQRCCY() {
            return acqrccy;
        }

        /**
         * Sets the value of the acqrccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACQRCCY(String value) {
            this.acqrccy = value;
        }

        /**
         * Gets the value of the rtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTYP() {
            return rtyp;
        }

        /**
         * Sets the value of the rtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTYP(String value) {
            this.rtyp = value;
        }

        /**
         * Gets the value of the penatytyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENATYTYP() {
            return penatytyp;
        }

        /**
         * Sets the value of the penatytyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENATYTYP(String value) {
            this.penatytyp = value;
        }

        /**
         * Gets the value of the showninmaster property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHOWNINMASTER() {
            return showninmaster;
        }

        /**
         * Sets the value of the showninmaster property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHOWNINMASTER(String value) {
            this.showninmaster = value;
        }

        /**
         * Gets the value of the maxrt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXRT() {
            return maxrt;
        }

        /**
         * Sets the value of the maxrt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXRT(BigDecimal value) {
            this.maxrt = value;
        }

        /**
         * Gets the value of the minrt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINRT() {
            return minrt;
        }

        /**
         * Sets the value of the minrt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINRT(BigDecimal value) {
            this.minrt = value;
        }

        /**
         * Gets the value of the resttenor property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRESTTENOR() {
            return resttenor;
        }

        /**
         * Sets the value of the resttenor property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRESTTENOR(BigDecimal value) {
            this.resttenor = value;
        }

        /**
         * Gets the value of the borrowlendid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBORROWLENDID() {
            return borrowlendid;
        }

        /**
         * Sets the value of the borrowlendid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBORROWLENDID(String value) {
            this.borrowlendid = value;
        }

        /**
         * Gets the value of the rtcalctyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTCALCTYP() {
            return rtcalctyp;
        }

        /**
         * Sets the value of the rtcalctyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTCALCTYP(String value) {
            this.rtcalctyp = value;
        }

        /**
         * Gets the value of the custmarg property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCUSTMARG() {
            return custmarg;
        }

        /**
         * Sets the value of the custmarg property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCUSTMARG(BigDecimal value) {
            this.custmarg = value;
        }

        /**
         * Gets the value of the levelno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLEVELNO() {
            return levelno;
        }

        /**
         * Sets the value of the levelno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLEVELNO(BigDecimal value) {
            this.levelno = value;
        }

        /**
         * Gets the value of the bulkamtflg property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBULKAMTFLG() {
            return bulkamtflg;
        }

        /**
         * Sets the value of the bulkamtflg property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBULKAMTFLG(String value) {
            this.bulkamtflg = value;
        }

        /**
         * Gets the value of the depositrtcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEPOSITRTCD() {
            return depositrtcd;
        }

        /**
         * Sets the value of the depositrtcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEPOSITRTCD(String value) {
            this.depositrtcd = value;
        }

        /**
         * Gets the value of the nounit property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOUNIT() {
            return nounit;
        }

        /**
         * Sets the value of the nounit property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOUNIT(String value) {
            this.nounit = value;
        }

        /**
         * Gets the value of the nounits property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOUNITS() {
            return nounits;
        }

        /**
         * Sets the value of the nounits property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOUNITS(BigDecimal value) {
            this.nounits = value;
        }

        /**
         * Gets the value of the ratcdusge property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATCDUSGE() {
            return ratcdusge;
        }

        /**
         * Sets the value of the ratcdusge property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATCDUSGE(String value) {
            this.ratcdusge = value;
        }

        /**
         * Gets the value of the discaccapp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISCACCAPP() {
            return discaccapp;
        }

        /**
         * Sets the value of the discaccapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISCACCAPP(String value) {
            this.discaccapp = value;
        }

        /**
         * Gets the value of the denomitorbasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDENOMITORBASIS() {
            return denomitorbasis;
        }

        /**
         * Sets the value of the denomitorbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDENOMITORBASIS(String value) {
            this.denomitorbasis = value;
        }

        /**
         * Gets the value of the basis366 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASIS366() {
            return basis366;
        }

        /**
         * Sets the value of the basis366 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASIS366(String value) {
            this.basis366 = value;
        }

        /**
         * Gets the value of the nointpre property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOINTPRE() {
            return nointpre;
        }

        /**
         * Sets the value of the nointpre property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOINTPRE(BigDecimal value) {
            this.nointpre = value;
        }

        /**
         * Gets the value of the minsprd property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINSPRD() {
            return minsprd;
        }

        /**
         * Sets the value of the minsprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINSPRD(BigDecimal value) {
            this.minsprd = value;
        }

        /**
         * Gets the value of the maxsprd property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXSPRD() {
            return maxsprd;
        }

        /**
         * Sets the value of the maxsprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXSPRD(BigDecimal value) {
            this.maxsprd = value;
        }

        /**
         * Gets the value of the component property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENT() {
            return component;
        }

        /**
         * Sets the value of the component property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENT(String value) {
            this.component = value;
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
         * Gets the value of the changeduramnd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHANGEDURAMND() {
            return changeduramnd;
        }

        /**
         * Sets the value of the changeduramnd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHANGEDURAMND(String value) {
            this.changeduramnd = value;
        }

        /**
         * Gets the value of the ccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Sets the value of the ccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Gets the value of the evnt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNT() {
            return evnt;
        }

        /**
         * Sets the value of the evnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNT(String value) {
            this.evnt = value;
        }

        /**
         * Gets the value of the evntdesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNTDESC() {
            return evntdesc;
        }

        /**
         * Sets the value of the evntdesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNTDESC(String value) {
            this.evntdesc = value;
        }

        /**
         * Gets the value of the compdesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPDESC() {
            return compdesc;
        }

        /**
         * Sets the value of the compdesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPDESC(String value) {
            this.compdesc = value;
        }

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
         * Gets the value of the effectiverate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEFFECTIVERATE() {
            return effectiverate;
        }

        /**
         * Sets the value of the effectiverate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEFFECTIVERATE(BigDecimal value) {
            this.effectiverate = value;
        }

        /**
         * Gets the value of the extpricingreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPRICINGREQD() {
            return extpricingreqd;
        }

        /**
         * Sets the value of the extpricingreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPRICINGREQD(String value) {
            this.extpricingreqd = value;
        }

        /**
         * Gets the value of the rfrbasecompmeth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRBASECOMPMETH() {
            return rfrbasecompmeth;
        }

        /**
         * Sets the value of the rfrbasecompmeth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRBASECOMPMETH(String value) {
            this.rfrbasecompmeth = value;
        }

        /**
         * Gets the value of the rfrcomponent property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRCOMPONENT() {
            return rfrcomponent;
        }

        /**
         * Sets the value of the rfrcomponent property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRCOMPONENT(String value) {
            this.rfrcomponent = value;
        }

        /**
         * Gets the value of the rfrintprofitrollover property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRINTPROFITROLLOVER() {
            return rfrintprofitrollover;
        }

        /**
         * Sets the value of the rfrintprofitrollover property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRINTPROFITROLLOVER(String value) {
            this.rfrintprofitrollover = value;
        }

        /**
         * Gets the value of the rfrlastrecentmethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRLASTRECENTMETHOD() {
            return rfrlastrecentmethod;
        }

        /**
         * Sets the value of the rfrlastrecentmethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRLASTRECENTMETHOD(String value) {
            this.rfrlastrecentmethod = value;
        }

        /**
         * Gets the value of the rfrlastresetmethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRLASTRESETMETHOD() {
            return rfrlastresetmethod;
        }

        /**
         * Sets the value of the rfrlastresetmethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRLASTRESETMETHOD(String value) {
            this.rfrlastresetmethod = value;
        }

        /**
         * Gets the value of the rfrlockoutmethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRLOCKOUTMETHOD() {
            return rfrlockoutmethod;
        }

        /**
         * Sets the value of the rfrlockoutmethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRLOCKOUTMETHOD(String value) {
            this.rfrlockoutmethod = value;
        }

        /**
         * Gets the value of the rfrlockoutmethoddays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRFRLOCKOUTMETHODDAYS() {
            return rfrlockoutmethoddays;
        }

        /**
         * Sets the value of the rfrlockoutmethoddays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRFRLOCKOUTMETHODDAYS(BigDecimal value) {
            this.rfrlockoutmethoddays = value;
        }

        /**
         * Gets the value of the rfrlookbackmethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRLOOKBACKMETHOD() {
            return rfrlookbackmethod;
        }

        /**
         * Sets the value of the rfrlookbackmethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRLOOKBACKMETHOD(String value) {
            this.rfrlookbackmethod = value;
        }

        /**
         * Gets the value of the rfrlookbackmethoddays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRFRLOOKBACKMETHODDAYS() {
            return rfrlookbackmethoddays;
        }

        /**
         * Sets the value of the rfrlookbackmethoddays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRFRLOOKBACKMETHODDAYS(BigDecimal value) {
            this.rfrlookbackmethoddays = value;
        }

        /**
         * Gets the value of the rfrmargcompmeth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRMARGCOMPMETH() {
            return rfrmargcompmeth;
        }

        /**
         * Sets the value of the rfrmargcompmeth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRMARGCOMPMETH(String value) {
            this.rfrmargcompmeth = value;
        }

        /**
         * Gets the value of the rfrmethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRMETHOD() {
            return rfrmethod;
        }

        /**
         * Sets the value of the rfrmethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRMETHOD(String value) {
            this.rfrmethod = value;
        }

        /**
         * Gets the value of the rfrmethoddays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRFRMETHODDAYS() {
            return rfrmethoddays;
        }

        /**
         * Sets the value of the rfrmethoddays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRFRMETHODDAYS(BigDecimal value) {
            this.rfrmethoddays = value;
        }

        /**
         * Gets the value of the rfrpaymentdelaymethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRPAYMENTDELAYMETHOD() {
            return rfrpaymentdelaymethod;
        }

        /**
         * Sets the value of the rfrpaymentdelaymethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRPAYMENTDELAYMETHOD(String value) {
            this.rfrpaymentdelaymethod = value;
        }

        /**
         * Gets the value of the rfrpaymentdelaymethoddays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRFRPAYMENTDELAYMETHODDAYS() {
            return rfrpaymentdelaymethoddays;
        }

        /**
         * Sets the value of the rfrpaymentdelaymethoddays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRFRPAYMENTDELAYMETHODDAYS(BigDecimal value) {
            this.rfrpaymentdelaymethoddays = value;
        }

        /**
         * Gets the value of the rfrplainmethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRPLAINMETHOD() {
            return rfrplainmethod;
        }

        /**
         * Sets the value of the rfrplainmethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRPLAINMETHOD(String value) {
            this.rfrplainmethod = value;
        }

        /**
         * Gets the value of the rfrspreadadjcompmeth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRSPREADADJCOMPMETH() {
            return rfrspreadadjcompmeth;
        }

        /**
         * Sets the value of the rfrspreadadjcompmeth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRSPREADADJCOMPMETH(String value) {
            this.rfrspreadadjcompmeth = value;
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
         * Gets the value of the rfrratetype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRRATETYPE() {
            return rfrratetype;
        }

        /**
         * Sets the value of the rfrratetype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRRATETYPE(String value) {
            this.rfrratetype = value;
        }

        /**
         * Gets the value of the rfrratecompoundingmethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRRATECOMPOUNDINGMETHOD() {
            return rfrratecompoundingmethod;
        }

        /**
         * Sets the value of the rfrratecompoundingmethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRRATECOMPOUNDINGMETHOD(String value) {
            this.rfrratecompoundingmethod = value;
        }

        /**
         * Gets the value of the rfrratecomproundunit property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRFRRATECOMPROUNDUNIT() {
            return rfrratecomproundunit;
        }

        /**
         * Sets the value of the rfrratecomproundunit property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRFRRATECOMPROUNDUNIT(BigDecimal value) {
            this.rfrratecomproundunit = value;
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

        /**
         * Gets the value of the compcalendar property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPCALENDAR() {
            return compcalendar;
        }

        /**
         * Sets the value of the compcalendar property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPCALENDAR(String value) {
            this.compcalendar = value;
        }

        /**
         * Gets the value of the financialcenter property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFINANCIALCENTER() {
            return financialcenter;
        }

        /**
         * Sets the value of the financialcenter property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFINANCIALCENTER(String value) {
            this.financialcenter = value;
        }

        /**
         * Gets the value of the paymentdelayusecd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDELAYUSECD() {
            return paymentdelayusecd;
        }

        /**
         * Sets the value of the paymentdelayusecd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDELAYUSECD(String value) {
            this.paymentdelayusecd = value;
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
     *         <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACQUIRDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCREQUIRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRUALCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PENALTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHOWINMASTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAXRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RESETTENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MINRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BORROW_LEND_IND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATECALCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LEVELNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BULKAMTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DEPOSITASRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOUNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISACCRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DENOMINATORBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BASIS366" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOINTPERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MINSPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXSPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CHNGDRNGAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTCALC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "intbasis",
        "rate",
        "ratecd",
        "spread",
        "status",
        "acquirdamt",
        "waiver",
        "accrequird",
        "accrualccy",
        "rttyp",
        "penaltytyp",
        "showinmaster",
        "maxrt",
        "resettenor",
        "minrt",
        "borrowlendind",
        "ratecalctyp",
        "custmargin",
        "levelno",
        "bulkamtflag",
        "depositasrtcd",
        "unit",
        "nounits",
        "ratcd",
        "disaccrapp",
        "denominatorbasis",
        "basis366",
        "nointperiod",
        "minspread",
        "maxspread",
        "margin",
        "component",
        "conrefno",
        "valdt",
        "trdt",
        "chngdrngamd",
        "ccy",
        "event",
        "esn",
        "pesn",
        "amtcalc"
    })
    public static class IntrestView {

        @XmlElement(name = "INTBASIS")
        protected BigDecimal intbasis;
        @XmlElement(name = "RATE")
        protected BigDecimal rate;
        @XmlElement(name = "RATECD")
        protected String ratecd;
        @XmlElement(name = "SPREAD")
        protected BigDecimal spread;
        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "ACQUIRDAMT")
        protected BigDecimal acquirdamt;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "ACCREQUIRD")
        protected String accrequird;
        @XmlElement(name = "ACCRUALCCY")
        protected String accrualccy;
        @XmlElement(name = "RTTYP")
        protected String rttyp;
        @XmlElement(name = "PENALTYTYP")
        protected String penaltytyp;
        @XmlElement(name = "SHOWINMASTER")
        protected String showinmaster;
        @XmlElement(name = "MAXRT")
        protected BigDecimal maxrt;
        @XmlElement(name = "RESETTENOR")
        protected BigDecimal resettenor;
        @XmlElement(name = "MINRT")
        protected BigDecimal minrt;
        @XmlElement(name = "BORROW_LEND_IND")
        protected String borrowlendind;
        @XmlElement(name = "RATECALCTYP")
        protected String ratecalctyp;
        @XmlElement(name = "CUSTMARGIN")
        protected BigDecimal custmargin;
        @XmlElement(name = "LEVELNO")
        protected BigDecimal levelno;
        @XmlElement(name = "BULKAMTFLAG")
        protected String bulkamtflag;
        @XmlElement(name = "DEPOSITASRTCD")
        protected String depositasrtcd;
        @XmlElement(name = "UNIT")
        protected String unit;
        @XmlElement(name = "NOUNITS")
        protected BigDecimal nounits;
        @XmlElement(name = "RATCD")
        protected String ratcd;
        @XmlElement(name = "DISACCRAPP")
        protected String disaccrapp;
        @XmlElement(name = "DENOMINATORBASIS")
        protected String denominatorbasis;
        @XmlElement(name = "BASIS366")
        protected String basis366;
        @XmlElement(name = "NOINTPERIOD")
        protected BigDecimal nointperiod;
        @XmlElement(name = "MINSPREAD")
        protected BigDecimal minspread;
        @XmlElement(name = "MAXSPREAD")
        protected BigDecimal maxspread;
        @XmlElement(name = "MARGIN")
        protected BigDecimal margin;
        @XmlElement(name = "COMPONENT")
        protected String component;
        @XmlElement(name = "CONREFNO")
        protected String conrefno;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "TRDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar trdt;
        @XmlElement(name = "CHNGDRNGAMD")
        protected String chngdrngamd;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "PESN")
        protected BigDecimal pesn;
        @XmlElement(name = "AMTCALC")
        protected BigDecimal amtcalc;

        /**
         * Gets the value of the intbasis property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINTBASIS() {
            return intbasis;
        }

        /**
         * Sets the value of the intbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINTBASIS(BigDecimal value) {
            this.intbasis = value;
        }

        /**
         * Gets the value of the rate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATE() {
            return rate;
        }

        /**
         * Sets the value of the rate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATE(BigDecimal value) {
            this.rate = value;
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
         * Gets the value of the status property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATUS() {
            return status;
        }

        /**
         * Sets the value of the status property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATUS(String value) {
            this.status = value;
        }

        /**
         * Gets the value of the acquirdamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACQUIRDAMT() {
            return acquirdamt;
        }

        /**
         * Sets the value of the acquirdamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACQUIRDAMT(BigDecimal value) {
            this.acquirdamt = value;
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
         * Gets the value of the accrequird property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCREQUIRD() {
            return accrequird;
        }

        /**
         * Sets the value of the accrequird property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCREQUIRD(String value) {
            this.accrequird = value;
        }

        /**
         * Gets the value of the accrualccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRUALCCY() {
            return accrualccy;
        }

        /**
         * Sets the value of the accrualccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRUALCCY(String value) {
            this.accrualccy = value;
        }

        /**
         * Gets the value of the rttyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTTYP() {
            return rttyp;
        }

        /**
         * Sets the value of the rttyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTTYP(String value) {
            this.rttyp = value;
        }

        /**
         * Gets the value of the penaltytyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENALTYTYP() {
            return penaltytyp;
        }

        /**
         * Sets the value of the penaltytyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENALTYTYP(String value) {
            this.penaltytyp = value;
        }

        /**
         * Gets the value of the showinmaster property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHOWINMASTER() {
            return showinmaster;
        }

        /**
         * Sets the value of the showinmaster property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHOWINMASTER(String value) {
            this.showinmaster = value;
        }

        /**
         * Gets the value of the maxrt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXRT() {
            return maxrt;
        }

        /**
         * Sets the value of the maxrt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXRT(BigDecimal value) {
            this.maxrt = value;
        }

        /**
         * Gets the value of the resettenor property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRESETTENOR() {
            return resettenor;
        }

        /**
         * Sets the value of the resettenor property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRESETTENOR(BigDecimal value) {
            this.resettenor = value;
        }

        /**
         * Gets the value of the minrt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINRT() {
            return minrt;
        }

        /**
         * Sets the value of the minrt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINRT(BigDecimal value) {
            this.minrt = value;
        }

        /**
         * Gets the value of the borrowlendind property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBORROWLENDIND() {
            return borrowlendind;
        }

        /**
         * Sets the value of the borrowlendind property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBORROWLENDIND(String value) {
            this.borrowlendind = value;
        }

        /**
         * Gets the value of the ratecalctyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECALCTYP() {
            return ratecalctyp;
        }

        /**
         * Sets the value of the ratecalctyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECALCTYP(String value) {
            this.ratecalctyp = value;
        }

        /**
         * Gets the value of the custmargin property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCUSTMARGIN() {
            return custmargin;
        }

        /**
         * Sets the value of the custmargin property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCUSTMARGIN(BigDecimal value) {
            this.custmargin = value;
        }

        /**
         * Gets the value of the levelno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLEVELNO() {
            return levelno;
        }

        /**
         * Sets the value of the levelno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLEVELNO(BigDecimal value) {
            this.levelno = value;
        }

        /**
         * Gets the value of the bulkamtflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBULKAMTFLAG() {
            return bulkamtflag;
        }

        /**
         * Sets the value of the bulkamtflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBULKAMTFLAG(String value) {
            this.bulkamtflag = value;
        }

        /**
         * Gets the value of the depositasrtcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEPOSITASRTCD() {
            return depositasrtcd;
        }

        /**
         * Sets the value of the depositasrtcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEPOSITASRTCD(String value) {
            this.depositasrtcd = value;
        }

        /**
         * Gets the value of the unit property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNIT() {
            return unit;
        }

        /**
         * Sets the value of the unit property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNIT(String value) {
            this.unit = value;
        }

        /**
         * Gets the value of the nounits property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOUNITS() {
            return nounits;
        }

        /**
         * Sets the value of the nounits property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOUNITS(BigDecimal value) {
            this.nounits = value;
        }

        /**
         * Gets the value of the ratcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATCD() {
            return ratcd;
        }

        /**
         * Sets the value of the ratcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATCD(String value) {
            this.ratcd = value;
        }

        /**
         * Gets the value of the disaccrapp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISACCRAPP() {
            return disaccrapp;
        }

        /**
         * Sets the value of the disaccrapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISACCRAPP(String value) {
            this.disaccrapp = value;
        }

        /**
         * Gets the value of the denominatorbasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDENOMINATORBASIS() {
            return denominatorbasis;
        }

        /**
         * Sets the value of the denominatorbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDENOMINATORBASIS(String value) {
            this.denominatorbasis = value;
        }

        /**
         * Gets the value of the basis366 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASIS366() {
            return basis366;
        }

        /**
         * Sets the value of the basis366 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASIS366(String value) {
            this.basis366 = value;
        }

        /**
         * Gets the value of the nointperiod property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOINTPERIOD() {
            return nointperiod;
        }

        /**
         * Sets the value of the nointperiod property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOINTPERIOD(BigDecimal value) {
            this.nointperiod = value;
        }

        /**
         * Gets the value of the minspread property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINSPREAD() {
            return minspread;
        }

        /**
         * Sets the value of the minspread property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINSPREAD(BigDecimal value) {
            this.minspread = value;
        }

        /**
         * Gets the value of the maxspread property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXSPREAD() {
            return maxspread;
        }

        /**
         * Sets the value of the maxspread property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXSPREAD(BigDecimal value) {
            this.maxspread = value;
        }

        /**
         * Gets the value of the margin property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMARGIN() {
            return margin;
        }

        /**
         * Sets the value of the margin property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMARGIN(BigDecimal value) {
            this.margin = value;
        }

        /**
         * Gets the value of the component property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENT() {
            return component;
        }

        /**
         * Sets the value of the component property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENT(String value) {
            this.component = value;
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
         * Gets the value of the valdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALDT() {
            return valdt;
        }

        /**
         * Sets the value of the valdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALDT(XMLGregorianCalendar value) {
            this.valdt = value;
        }

        /**
         * Gets the value of the trdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTRDT() {
            return trdt;
        }

        /**
         * Sets the value of the trdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTRDT(XMLGregorianCalendar value) {
            this.trdt = value;
        }

        /**
         * Gets the value of the chngdrngamd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHNGDRNGAMD() {
            return chngdrngamd;
        }

        /**
         * Sets the value of the chngdrngamd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHNGDRNGAMD(String value) {
            this.chngdrngamd = value;
        }

        /**
         * Gets the value of the ccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Sets the value of the ccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Gets the value of the event property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENT() {
            return event;
        }

        /**
         * Sets the value of the event property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENT(String value) {
            this.event = value;
        }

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
         * Gets the value of the pesn property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPESN() {
            return pesn;
        }

        /**
         * Sets the value of the pesn property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPESN(BigDecimal value) {
            this.pesn = value;
        }

        /**
         * Gets the value of the amtcalc property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTCALC() {
            return amtcalc;
        }

        /**
         * Sets the value of the amtcalc property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTCALC(BigDecimal value) {
            this.amtcalc = value;
        }

    }

}
