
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
 * <p>Java class for LDVamiContract-Modify-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="LDVamiContract-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="VALDT_LAMD" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PRINCIPAL_CHNG" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MDTE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENTLOG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SUBSYSSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnSetlDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Advices" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnAdvDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Intrest" type="{http://fcubs.ofss.com/service/FCUBSLDService}Cfctrihg-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnChgDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnTax-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnMIS-Modify-IO-Type" minOccurs="0"/>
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
@XmlType(name = "LDVamiContract-Modify-IO-Type", propOrder = {
    "contrefno",
    "startdt",
    "amddt",
    "latevnseqno",
    "valdtlamd",
    "principalchng",
    "mdte",
    "authstat",
    "eventlog",
    "subsysstat",
    "settlements",
    "advices",
    "intrest",
    "charges",
    "taxes",
    "misdetails",
    "txnudfdetails"
})
public class LDVamiContractModifyIOType {

    @XmlElement(name = "CONTREFNO", required = true)
    protected String contrefno;
    @XmlElement(name = "STARTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar startdt;
    @XmlElement(name = "AMDDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar amddt;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "VALDT_LAMD")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdtlamd;
    @XmlElement(name = "PRINCIPAL_CHNG")
    protected BigDecimal principalchng;
    @XmlElement(name = "MDTE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar mdte;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "EVENTLOG")
    protected String eventlog;
    @XmlElement(name = "SUBSYSSTAT")
    protected String subsysstat;
    @XmlElement(name = "Settlements")
    protected TxnSetlDtlsModifyIOType settlements;
    @XmlElement(name = "Advices")
    protected TxnAdvDtlsModifyIOType advices;
    @XmlElement(name = "Intrest")
    protected CfctrihgModifyIOType intrest;
    @XmlElement(name = "Charges")
    protected TxnChgDtlsModifyIOType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxModifyIOType taxes;
    @XmlElement(name = "Misdetails")
    protected TxnMISModifyIOType misdetails;
    @XmlElement(name = "TXNUDFDETAILS")
    protected List<TXNUDFDETAILSType> txnudfdetails;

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
     * Gets the value of the startdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSTARTDT() {
        return startdt;
    }

    /**
     * Sets the value of the startdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSTARTDT(XMLGregorianCalendar value) {
        this.startdt = value;
    }

    /**
     * Gets the value of the amddt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAMDDT() {
        return amddt;
    }

    /**
     * Sets the value of the amddt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAMDDT(XMLGregorianCalendar value) {
        this.amddt = value;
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
     * Gets the value of the valdtlamd property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALDTLAMD() {
        return valdtlamd;
    }

    /**
     * Sets the value of the valdtlamd property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALDTLAMD(XMLGregorianCalendar value) {
        this.valdtlamd = value;
    }

    /**
     * Gets the value of the principalchng property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPRINCIPALCHNG() {
        return principalchng;
    }

    /**
     * Sets the value of the principalchng property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPRINCIPALCHNG(BigDecimal value) {
        this.principalchng = value;
    }

    /**
     * Gets the value of the mdte property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMDTE() {
        return mdte;
    }

    /**
     * Sets the value of the mdte property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMDTE(XMLGregorianCalendar value) {
        this.mdte = value;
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
     * Gets the value of the eventlog property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEVENTLOG() {
        return eventlog;
    }

    /**
     * Sets the value of the eventlog property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEVENTLOG(String value) {
        this.eventlog = value;
    }

    /**
     * Gets the value of the subsysstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUBSYSSTAT() {
        return subsysstat;
    }

    /**
     * Sets the value of the subsysstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUBSYSSTAT(String value) {
        this.subsysstat = value;
    }

    /**
     * Gets the value of the settlements property.
     * 
     * @return
     *     possible object is
     *     {@link TxnSetlDtlsModifyIOType }
     *     
     */
    public TxnSetlDtlsModifyIOType getSettlements() {
        return settlements;
    }

    /**
     * Sets the value of the settlements property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnSetlDtlsModifyIOType }
     *     
     */
    public void setSettlements(TxnSetlDtlsModifyIOType value) {
        this.settlements = value;
    }

    /**
     * Gets the value of the advices property.
     * 
     * @return
     *     possible object is
     *     {@link TxnAdvDtlsModifyIOType }
     *     
     */
    public TxnAdvDtlsModifyIOType getAdvices() {
        return advices;
    }

    /**
     * Sets the value of the advices property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnAdvDtlsModifyIOType }
     *     
     */
    public void setAdvices(TxnAdvDtlsModifyIOType value) {
        this.advices = value;
    }

    /**
     * Gets the value of the intrest property.
     * 
     * @return
     *     possible object is
     *     {@link CfctrihgModifyIOType }
     *     
     */
    public CfctrihgModifyIOType getIntrest() {
        return intrest;
    }

    /**
     * Sets the value of the intrest property.
     * 
     * @param value
     *     allowed object is
     *     {@link CfctrihgModifyIOType }
     *     
     */
    public void setIntrest(CfctrihgModifyIOType value) {
        this.intrest = value;
    }

    /**
     * Gets the value of the charges property.
     * 
     * @return
     *     possible object is
     *     {@link TxnChgDtlsModifyIOType }
     *     
     */
    public TxnChgDtlsModifyIOType getCharges() {
        return charges;
    }

    /**
     * Sets the value of the charges property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnChgDtlsModifyIOType }
     *     
     */
    public void setCharges(TxnChgDtlsModifyIOType value) {
        this.charges = value;
    }

    /**
     * Gets the value of the taxes property.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxModifyIOType }
     *     
     */
    public TxnTaxModifyIOType getTaxes() {
        return taxes;
    }

    /**
     * Sets the value of the taxes property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxModifyIOType }
     *     
     */
    public void setTaxes(TxnTaxModifyIOType value) {
        this.taxes = value;
    }

    /**
     * Gets the value of the misdetails property.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISModifyIOType }
     *     
     */
    public TxnMISModifyIOType getMisdetails() {
        return misdetails;
    }

    /**
     * Sets the value of the misdetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISModifyIOType }
     *     
     */
    public void setMisdetails(TxnMISModifyIOType value) {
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

}
