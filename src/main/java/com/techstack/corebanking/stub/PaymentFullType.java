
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
 * <p>Java class for Payment-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="Payment-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FCCREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CPTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NET_AMOUNT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LIMITDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LIMITAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PREPMTPENRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PREPMTPENAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PAYMNTREM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DISRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LIQDFACEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PREPMTADJAMT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ADDADJUST_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EFFFROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TOTPREPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PREPMTBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PREPMTEFFFROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="OLDMATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NEWMATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="OUTSTANDING_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LCYEQVTTOTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LCYEQVTTOTPREPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LCYEQVTLIMITAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LCYEQVTLIQDFACEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="COUNTRPRYNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PREV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEXT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="OUTBALREP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEGATIVEAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LCYNEGATIVEAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CHKR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXT_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRE_CLOSURE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Payment-Breakup" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FCCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TAXPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTPREPAY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PAYRECIEVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Pay-Log" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVRCHKRDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="REVCHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVRMDTSTMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="REVMAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnSetlDtls-Full-Type" minOccurs="0"/>
 *         <element name="Advices" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnAdvDtls-Full-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnChgDtls-Full-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnTax-Full-Type" minOccurs="0"/>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnMIS-Full-Type" minOccurs="0"/>
 *         <element name="TXNUDFDETAILS" type="{http://fcubs.ofss.com/service/FCUBSLDService}TXNUDFDETAILSType" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Payment-Full-Type", propOrder = {
    "fccref",
    "prdcd",
    "cpty",
    "stat",
    "ccy",
    "xref",
    "valdt",
    "netamountsettled",
    "limitdt",
    "limitamt",
    "prepmtpenrate",
    "prepmtpenamt",
    "paymntrem",
    "disrate",
    "liqdfaceval",
    "prepmtadjamt1",
    "addadjustamt",
    "efffrom",
    "totprepaid",
    "prepmtbasis",
    "prepmtefffrom",
    "oldmatdt",
    "newmatdt",
    "outstandingbal",
    "lcyeqvttotpaid",
    "lcyeqvttotprepaid",
    "lcyeqvtlimitamt",
    "lcyeqvtliqdfacevalue",
    "countrprynam",
    "prev",
    "next",
    "outbalrep",
    "negativeamtsettl",
    "lcynegativeamount",
    "chkr",
    "chkdttime",
    "txnstat",
    "authstat",
    "mker",
    "makdttime",
    "extcharge",
    "preclosure",
    "paymentBreakup",
    "payLog",
    "settlements",
    "advices",
    "charges",
    "taxes",
    "misdetails",
    "txnudfdetails"
})
public class PaymentFullType {

    @XmlElement(name = "FCCREF", required = true)
    protected String fccref;
    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "CPTY")
    protected String cpty;
    @XmlElement(name = "STAT")
    protected String stat;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "NET_AMOUNT_SETTLED")
    protected BigDecimal netamountsettled;
    @XmlElement(name = "LIMITDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar limitdt;
    @XmlElement(name = "LIMITAMT")
    protected BigDecimal limitamt;
    @XmlElement(name = "PREPMTPENRATE")
    protected BigDecimal prepmtpenrate;
    @XmlElement(name = "PREPMTPENAMT")
    protected BigDecimal prepmtpenamt;
    @XmlElement(name = "PAYMNTREM")
    protected String paymntrem;
    @XmlElement(name = "DISRATE")
    protected BigDecimal disrate;
    @XmlElement(name = "LIQDFACEVAL")
    protected BigDecimal liqdfaceval;
    @XmlElement(name = "PREPMTADJAMT1")
    protected BigDecimal prepmtadjamt1;
    @XmlElement(name = "ADDADJUST_AMT")
    protected BigDecimal addadjustamt;
    @XmlElement(name = "EFFFROM")
    protected String efffrom;
    @XmlElement(name = "TOTPREPAID")
    protected BigDecimal totprepaid;
    @XmlElement(name = "PREPMTBASIS")
    protected String prepmtbasis;
    @XmlElement(name = "PREPMTEFFFROM")
    protected String prepmtefffrom;
    @XmlElement(name = "OLDMATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar oldmatdt;
    @XmlElement(name = "NEWMATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar newmatdt;
    @XmlElement(name = "OUTSTANDING_BAL")
    protected BigDecimal outstandingbal;
    @XmlElement(name = "LCYEQVTTOTPAID")
    protected BigDecimal lcyeqvttotpaid;
    @XmlElement(name = "LCYEQVTTOTPREPAID")
    protected BigDecimal lcyeqvttotprepaid;
    @XmlElement(name = "LCYEQVTLIMITAMT")
    protected BigDecimal lcyeqvtlimitamt;
    @XmlElement(name = "LCYEQVTLIQDFACEVALUE")
    protected BigDecimal lcyeqvtliqdfacevalue;
    @XmlElement(name = "COUNTRPRYNAM")
    protected String countrprynam;
    @XmlElement(name = "PREV")
    protected BigDecimal prev;
    @XmlElement(name = "NEXT")
    protected BigDecimal next;
    @XmlElement(name = "OUTBALREP")
    protected BigDecimal outbalrep;
    @XmlElement(name = "NEGATIVEAMTSETTL")
    protected BigDecimal negativeamtsettl;
    @XmlElement(name = "LCYNEGATIVEAMOUNT")
    protected BigDecimal lcynegativeamount;
    @XmlElement(name = "CHKR")
    protected String chkr;
    @XmlElement(name = "CHKDTTIME")
    protected String chkdttime;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "MKER")
    protected String mker;
    @XmlElement(name = "MAKDTTIME")
    protected String makdttime;
    @XmlElement(name = "EXT_CHARGE")
    protected String extcharge;
    @XmlElement(name = "PRE_CLOSURE")
    protected String preclosure;
    @XmlElement(name = "Payment-Breakup")
    protected List<PaymentFullType.PaymentBreakup> paymentBreakup;
    @XmlElement(name = "Pay-Log")
    protected PaymentFullType.PayLog payLog;
    @XmlElement(name = "Settlements")
    protected TxnSetlDtlsFullType settlements;
    @XmlElement(name = "Advices")
    protected TxnAdvDtlsFullType advices;
    @XmlElement(name = "Charges")
    protected TxnChgDtlsFullType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxFullType taxes;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;
    @XmlElement(name = "TXNUDFDETAILS")
    protected List<TXNUDFDETAILSType> txnudfdetails;

    /**
     * Gets the value of the fccref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFCCREF() {
        return fccref;
    }

    /**
     * Sets the value of the fccref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFCCREF(String value) {
        this.fccref = value;
    }

    /**
     * Gets the value of the prdcd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCD() {
        return prdcd;
    }

    /**
     * Sets the value of the prdcd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCD(String value) {
        this.prdcd = value;
    }

    /**
     * Gets the value of the cpty property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTY() {
        return cpty;
    }

    /**
     * Sets the value of the cpty property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTY(String value) {
        this.cpty = value;
    }

    /**
     * Gets the value of the stat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTAT() {
        return stat;
    }

    /**
     * Sets the value of the stat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTAT(String value) {
        this.stat = value;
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
     * Gets the value of the xref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXREF() {
        return xref;
    }

    /**
     * Sets the value of the xref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXREF(String value) {
        this.xref = value;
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
     * Gets the value of the netamountsettled property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNETAMOUNTSETTLED() {
        return netamountsettled;
    }

    /**
     * Sets the value of the netamountsettled property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNETAMOUNTSETTLED(BigDecimal value) {
        this.netamountsettled = value;
    }

    /**
     * Gets the value of the limitdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLIMITDT() {
        return limitdt;
    }

    /**
     * Sets the value of the limitdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLIMITDT(XMLGregorianCalendar value) {
        this.limitdt = value;
    }

    /**
     * Gets the value of the limitamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLIMITAMT() {
        return limitamt;
    }

    /**
     * Sets the value of the limitamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLIMITAMT(BigDecimal value) {
        this.limitamt = value;
    }

    /**
     * Gets the value of the prepmtpenrate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPREPMTPENRATE() {
        return prepmtpenrate;
    }

    /**
     * Sets the value of the prepmtpenrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPREPMTPENRATE(BigDecimal value) {
        this.prepmtpenrate = value;
    }

    /**
     * Gets the value of the prepmtpenamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPREPMTPENAMT() {
        return prepmtpenamt;
    }

    /**
     * Sets the value of the prepmtpenamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPREPMTPENAMT(BigDecimal value) {
        this.prepmtpenamt = value;
    }

    /**
     * Gets the value of the paymntrem property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMNTREM() {
        return paymntrem;
    }

    /**
     * Sets the value of the paymntrem property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMNTREM(String value) {
        this.paymntrem = value;
    }

    /**
     * Gets the value of the disrate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDISRATE() {
        return disrate;
    }

    /**
     * Sets the value of the disrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDISRATE(BigDecimal value) {
        this.disrate = value;
    }

    /**
     * Gets the value of the liqdfaceval property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLIQDFACEVAL() {
        return liqdfaceval;
    }

    /**
     * Sets the value of the liqdfaceval property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLIQDFACEVAL(BigDecimal value) {
        this.liqdfaceval = value;
    }

    /**
     * Gets the value of the prepmtadjamt1 property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPREPMTADJAMT1() {
        return prepmtadjamt1;
    }

    /**
     * Sets the value of the prepmtadjamt1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPREPMTADJAMT1(BigDecimal value) {
        this.prepmtadjamt1 = value;
    }

    /**
     * Gets the value of the addadjustamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getADDADJUSTAMT() {
        return addadjustamt;
    }

    /**
     * Sets the value of the addadjustamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setADDADJUSTAMT(BigDecimal value) {
        this.addadjustamt = value;
    }

    /**
     * Gets the value of the efffrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEFFFROM() {
        return efffrom;
    }

    /**
     * Sets the value of the efffrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEFFFROM(String value) {
        this.efffrom = value;
    }

    /**
     * Gets the value of the totprepaid property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTPREPAID() {
        return totprepaid;
    }

    /**
     * Sets the value of the totprepaid property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTPREPAID(BigDecimal value) {
        this.totprepaid = value;
    }

    /**
     * Gets the value of the prepmtbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPREPMTBASIS() {
        return prepmtbasis;
    }

    /**
     * Sets the value of the prepmtbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPREPMTBASIS(String value) {
        this.prepmtbasis = value;
    }

    /**
     * Gets the value of the prepmtefffrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPREPMTEFFFROM() {
        return prepmtefffrom;
    }

    /**
     * Sets the value of the prepmtefffrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPREPMTEFFFROM(String value) {
        this.prepmtefffrom = value;
    }

    /**
     * Gets the value of the oldmatdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getOLDMATDT() {
        return oldmatdt;
    }

    /**
     * Sets the value of the oldmatdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setOLDMATDT(XMLGregorianCalendar value) {
        this.oldmatdt = value;
    }

    /**
     * Gets the value of the newmatdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEWMATDT() {
        return newmatdt;
    }

    /**
     * Sets the value of the newmatdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEWMATDT(XMLGregorianCalendar value) {
        this.newmatdt = value;
    }

    /**
     * Gets the value of the outstandingbal property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOUTSTANDINGBAL() {
        return outstandingbal;
    }

    /**
     * Sets the value of the outstandingbal property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOUTSTANDINGBAL(BigDecimal value) {
        this.outstandingbal = value;
    }

    /**
     * Gets the value of the lcyeqvttotpaid property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLCYEQVTTOTPAID() {
        return lcyeqvttotpaid;
    }

    /**
     * Sets the value of the lcyeqvttotpaid property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLCYEQVTTOTPAID(BigDecimal value) {
        this.lcyeqvttotpaid = value;
    }

    /**
     * Gets the value of the lcyeqvttotprepaid property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLCYEQVTTOTPREPAID() {
        return lcyeqvttotprepaid;
    }

    /**
     * Sets the value of the lcyeqvttotprepaid property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLCYEQVTTOTPREPAID(BigDecimal value) {
        this.lcyeqvttotprepaid = value;
    }

    /**
     * Gets the value of the lcyeqvtlimitamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLCYEQVTLIMITAMT() {
        return lcyeqvtlimitamt;
    }

    /**
     * Sets the value of the lcyeqvtlimitamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLCYEQVTLIMITAMT(BigDecimal value) {
        this.lcyeqvtlimitamt = value;
    }

    /**
     * Gets the value of the lcyeqvtliqdfacevalue property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLCYEQVTLIQDFACEVALUE() {
        return lcyeqvtliqdfacevalue;
    }

    /**
     * Sets the value of the lcyeqvtliqdfacevalue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLCYEQVTLIQDFACEVALUE(BigDecimal value) {
        this.lcyeqvtliqdfacevalue = value;
    }

    /**
     * Gets the value of the countrprynam property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOUNTRPRYNAM() {
        return countrprynam;
    }

    /**
     * Sets the value of the countrprynam property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOUNTRPRYNAM(String value) {
        this.countrprynam = value;
    }

    /**
     * Gets the value of the prev property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPREV() {
        return prev;
    }

    /**
     * Sets the value of the prev property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPREV(BigDecimal value) {
        this.prev = value;
    }

    /**
     * Gets the value of the next property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNEXT() {
        return next;
    }

    /**
     * Sets the value of the next property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNEXT(BigDecimal value) {
        this.next = value;
    }

    /**
     * Gets the value of the outbalrep property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOUTBALREP() {
        return outbalrep;
    }

    /**
     * Sets the value of the outbalrep property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOUTBALREP(BigDecimal value) {
        this.outbalrep = value;
    }

    /**
     * Gets the value of the negativeamtsettl property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNEGATIVEAMTSETTL() {
        return negativeamtsettl;
    }

    /**
     * Sets the value of the negativeamtsettl property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNEGATIVEAMTSETTL(BigDecimal value) {
        this.negativeamtsettl = value;
    }

    /**
     * Gets the value of the lcynegativeamount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLCYNEGATIVEAMOUNT() {
        return lcynegativeamount;
    }

    /**
     * Sets the value of the lcynegativeamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLCYNEGATIVEAMOUNT(BigDecimal value) {
        this.lcynegativeamount = value;
    }

    /**
     * Gets the value of the chkr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHKR() {
        return chkr;
    }

    /**
     * Sets the value of the chkr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHKR(String value) {
        this.chkr = value;
    }

    /**
     * Gets the value of the chkdttime property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHKDTTIME() {
        return chkdttime;
    }

    /**
     * Sets the value of the chkdttime property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHKDTTIME(String value) {
        this.chkdttime = value;
    }

    /**
     * Gets the value of the txnstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNSTAT() {
        return txnstat;
    }

    /**
     * Sets the value of the txnstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNSTAT(String value) {
        this.txnstat = value;
    }

    /**
     * Gets the value of the authstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTAT() {
        return authstat;
    }

    /**
     * Sets the value of the authstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTAT(String value) {
        this.authstat = value;
    }

    /**
     * Gets the value of the mker property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMKER() {
        return mker;
    }

    /**
     * Sets the value of the mker property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMKER(String value) {
        this.mker = value;
    }

    /**
     * Gets the value of the makdttime property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKDTTIME() {
        return makdttime;
    }

    /**
     * Sets the value of the makdttime property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKDTTIME(String value) {
        this.makdttime = value;
    }

    /**
     * Gets the value of the extcharge property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTCHARGE() {
        return extcharge;
    }

    /**
     * Sets the value of the extcharge property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTCHARGE(String value) {
        this.extcharge = value;
    }

    /**
     * Gets the value of the preclosure property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRECLOSURE() {
        return preclosure;
    }

    /**
     * Sets the value of the preclosure property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRECLOSURE(String value) {
        this.preclosure = value;
    }

    /**
     * Gets the value of the paymentBreakup property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the paymentBreakup property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPaymentBreakup().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.PaymentBreakup }
     * 
     * 
     * @return
     *     The value of the paymentBreakup property.
     */
    public List<PaymentFullType.PaymentBreakup> getPaymentBreakup() {
        if (paymentBreakup == null) {
            paymentBreakup = new ArrayList<>();
        }
        return this.paymentBreakup;
    }

    /**
     * Gets the value of the payLog property.
     * 
     * @return
     *     possible object is
     *     {@link PaymentFullType.PayLog }
     *     
     */
    public PaymentFullType.PayLog getPayLog() {
        return payLog;
    }

    /**
     * Sets the value of the payLog property.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentFullType.PayLog }
     *     
     */
    public void setPayLog(PaymentFullType.PayLog value) {
        this.payLog = value;
    }

    /**
     * Gets the value of the settlements property.
     * 
     * @return
     *     possible object is
     *     {@link TxnSetlDtlsFullType }
     *     
     */
    public TxnSetlDtlsFullType getSettlements() {
        return settlements;
    }

    /**
     * Sets the value of the settlements property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnSetlDtlsFullType }
     *     
     */
    public void setSettlements(TxnSetlDtlsFullType value) {
        this.settlements = value;
    }

    /**
     * Gets the value of the advices property.
     * 
     * @return
     *     possible object is
     *     {@link TxnAdvDtlsFullType }
     *     
     */
    public TxnAdvDtlsFullType getAdvices() {
        return advices;
    }

    /**
     * Sets the value of the advices property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnAdvDtlsFullType }
     *     
     */
    public void setAdvices(TxnAdvDtlsFullType value) {
        this.advices = value;
    }

    /**
     * Gets the value of the charges property.
     * 
     * @return
     *     possible object is
     *     {@link TxnChgDtlsFullType }
     *     
     */
    public TxnChgDtlsFullType getCharges() {
        return charges;
    }

    /**
     * Sets the value of the charges property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnChgDtlsFullType }
     *     
     */
    public void setCharges(TxnChgDtlsFullType value) {
        this.charges = value;
    }

    /**
     * Gets the value of the taxes property.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxFullType }
     *     
     */
    public TxnTaxFullType getTaxes() {
        return taxes;
    }

    /**
     * Sets the value of the taxes property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxFullType }
     *     
     */
    public void setTaxes(TxnTaxFullType value) {
        this.taxes = value;
    }

    /**
     * Gets the value of the misdetails property.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISFullType }
     *     
     */
    public TxnMISFullType getMisdetails() {
        return misdetails;
    }

    /**
     * Sets the value of the misdetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISFullType }
     *     
     */
    public void setMisdetails(TxnMISFullType value) {
        this.misdetails = value;
    }

    /**
     * Gets the value of the txnudfdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the txnudfdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTXNUDFDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TXNUDFDETAILSType }
     * 
     * 
     * @return
     *     The value of the txnudfdetails property.
     */
    public List<TXNUDFDETAILSType> getTXNUDFDETAILS() {
        if (txnudfdetails == null) {
            txnudfdetails = new ArrayList<>();
        }
        return this.txnudfdetails;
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
     *         <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVRCHKRDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="REVCHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVRMDTSTMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="REVMAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "reversed",
        "revrchkrdtstamp",
        "revcheckerid",
        "revrmdtstmp",
        "revmaker"
    })
    public static class PayLog {

        @XmlElement(name = "REVERSED")
        protected String reversed;
        @XmlElement(name = "REVRCHKRDTSTAMP")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar revrchkrdtstamp;
        @XmlElement(name = "REVCHECKERID")
        protected String revcheckerid;
        @XmlElement(name = "REVRMDTSTMP")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar revrmdtstmp;
        @XmlElement(name = "REVMAKER")
        protected String revmaker;

        /**
         * Gets the value of the reversed property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVERSED() {
            return reversed;
        }

        /**
         * Sets the value of the reversed property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVERSED(String value) {
            this.reversed = value;
        }

        /**
         * Gets the value of the revrchkrdtstamp property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getREVRCHKRDTSTAMP() {
            return revrchkrdtstamp;
        }

        /**
         * Sets the value of the revrchkrdtstamp property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setREVRCHKRDTSTAMP(XMLGregorianCalendar value) {
            this.revrchkrdtstamp = value;
        }

        /**
         * Gets the value of the revcheckerid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVCHECKERID() {
            return revcheckerid;
        }

        /**
         * Sets the value of the revcheckerid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVCHECKERID(String value) {
            this.revcheckerid = value;
        }

        /**
         * Gets the value of the revrmdtstmp property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getREVRMDTSTMP() {
            return revrmdtstmp;
        }

        /**
         * Sets the value of the revrmdtstmp property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setREVRMDTSTMP(XMLGregorianCalendar value) {
            this.revrmdtstmp = value;
        }

        /**
         * Gets the value of the revmaker property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVMAKER() {
            return revmaker;
        }

        /**
         * Sets the value of the revmaker property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVMAKER(String value) {
            this.revmaker = value;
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
     *         <element name="FCCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TAXPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTPREPAY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PAYRECIEVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fccref",
        "comp",
        "amtdue",
        "amtpaid",
        "overdue",
        "taxpaid",
        "intprepay",
        "payrecieve"
    })
    public static class PaymentBreakup {

        @XmlElement(name = "FCCREF")
        protected String fccref;
        @XmlElement(name = "COMP", required = true)
        protected String comp;
        @XmlElement(name = "AMTDUE")
        protected BigDecimal amtdue;
        @XmlElement(name = "AMTPAID")
        protected BigDecimal amtpaid;
        @XmlElement(name = "OVERDUE")
        protected BigDecimal overdue;
        @XmlElement(name = "TAXPAID")
        protected BigDecimal taxpaid;
        @XmlElement(name = "INTPREPAY")
        protected BigDecimal intprepay;
        @XmlElement(name = "PAYRECIEVE")
        protected String payrecieve;

        /**
         * Gets the value of the fccref property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFCCREF() {
            return fccref;
        }

        /**
         * Sets the value of the fccref property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFCCREF(String value) {
            this.fccref = value;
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
         * Gets the value of the amtdue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTDUE() {
            return amtdue;
        }

        /**
         * Sets the value of the amtdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTDUE(BigDecimal value) {
            this.amtdue = value;
        }

        /**
         * Gets the value of the amtpaid property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTPAID() {
            return amtpaid;
        }

        /**
         * Sets the value of the amtpaid property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTPAID(BigDecimal value) {
            this.amtpaid = value;
        }

        /**
         * Gets the value of the overdue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOVERDUE() {
            return overdue;
        }

        /**
         * Sets the value of the overdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOVERDUE(BigDecimal value) {
            this.overdue = value;
        }

        /**
         * Gets the value of the taxpaid property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXPAID() {
            return taxpaid;
        }

        /**
         * Sets the value of the taxpaid property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXPAID(BigDecimal value) {
            this.taxpaid = value;
        }

        /**
         * Gets the value of the intprepay property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINTPREPAY() {
            return intprepay;
        }

        /**
         * Sets the value of the intprepay property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINTPREPAY(BigDecimal value) {
            this.intprepay = value;
        }

        /**
         * Gets the value of the payrecieve property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYRECIEVE() {
            return payrecieve;
        }

        /**
         * Sets the value of the payrecieve property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYRECIEVE(String value) {
            this.payrecieve = value;
        }

    }

}
