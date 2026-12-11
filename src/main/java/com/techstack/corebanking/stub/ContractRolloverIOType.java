
package com.techstack.corebanking.stub;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Contract-Rollover-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="Contract-Rollover-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Effective-Int-Rate" type="{http://fcubs.ofss.com/service/FCUBSLDService}Dactrtrt-Rollover-IO-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnSetlDtls-Rollover-IO-Type" minOccurs="0"/>
 *         <element name="Intrest" type="{http://fcubs.ofss.com/service/FCUBSLDService}Cfctrihg-Rollover-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnChgDtls-Rollover-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnTax-Rollover-IO-Type" minOccurs="0"/>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnMIS-Rollover-IO-Type" minOccurs="0"/>
 *         <element name="Advices" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnAdvDtls-Rollover-IO-Type" minOccurs="0"/>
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
@XmlType(name = "Contract-Rollover-IO-Type", propOrder = {
    "contrefno",
    "effectiveIntRate",
    "settlements",
    "intrest",
    "charges",
    "taxes",
    "misdetails",
    "advices",
    "txnudfdetails"
})
public class ContractRolloverIOType {

    @XmlElement(name = "CONTREFNO", required = true)
    protected String contrefno;
    @XmlElement(name = "Effective-Int-Rate")
    protected DactrtrtRolloverIOType effectiveIntRate;
    @XmlElement(name = "Settlements")
    protected TxnSetlDtlsRolloverIOType settlements;
    @XmlElement(name = "Intrest")
    protected CfctrihgRolloverIOType intrest;
    @XmlElement(name = "Charges")
    protected TxnChgDtlsRolloverIOType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxRolloverIOType taxes;
    @XmlElement(name = "Misdetails")
    protected TxnMISRolloverIOType misdetails;
    @XmlElement(name = "Advices")
    protected TxnAdvDtlsRolloverIOType advices;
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
     * Gets the value of the effectiveIntRate property.
     * 
     * @return
     *     possible object is
     *     {@link DactrtrtRolloverIOType }
     *     
     */
    public DactrtrtRolloverIOType getEffectiveIntRate() {
        return effectiveIntRate;
    }

    /**
     * Sets the value of the effectiveIntRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link DactrtrtRolloverIOType }
     *     
     */
    public void setEffectiveIntRate(DactrtrtRolloverIOType value) {
        this.effectiveIntRate = value;
    }

    /**
     * Gets the value of the settlements property.
     * 
     * @return
     *     possible object is
     *     {@link TxnSetlDtlsRolloverIOType }
     *     
     */
    public TxnSetlDtlsRolloverIOType getSettlements() {
        return settlements;
    }

    /**
     * Sets the value of the settlements property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnSetlDtlsRolloverIOType }
     *     
     */
    public void setSettlements(TxnSetlDtlsRolloverIOType value) {
        this.settlements = value;
    }

    /**
     * Gets the value of the intrest property.
     * 
     * @return
     *     possible object is
     *     {@link CfctrihgRolloverIOType }
     *     
     */
    public CfctrihgRolloverIOType getIntrest() {
        return intrest;
    }

    /**
     * Sets the value of the intrest property.
     * 
     * @param value
     *     allowed object is
     *     {@link CfctrihgRolloverIOType }
     *     
     */
    public void setIntrest(CfctrihgRolloverIOType value) {
        this.intrest = value;
    }

    /**
     * Gets the value of the charges property.
     * 
     * @return
     *     possible object is
     *     {@link TxnChgDtlsRolloverIOType }
     *     
     */
    public TxnChgDtlsRolloverIOType getCharges() {
        return charges;
    }

    /**
     * Sets the value of the charges property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnChgDtlsRolloverIOType }
     *     
     */
    public void setCharges(TxnChgDtlsRolloverIOType value) {
        this.charges = value;
    }

    /**
     * Gets the value of the taxes property.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxRolloverIOType }
     *     
     */
    public TxnTaxRolloverIOType getTaxes() {
        return taxes;
    }

    /**
     * Sets the value of the taxes property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxRolloverIOType }
     *     
     */
    public void setTaxes(TxnTaxRolloverIOType value) {
        this.taxes = value;
    }

    /**
     * Gets the value of the misdetails property.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISRolloverIOType }
     *     
     */
    public TxnMISRolloverIOType getMisdetails() {
        return misdetails;
    }

    /**
     * Sets the value of the misdetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISRolloverIOType }
     *     
     */
    public void setMisdetails(TxnMISRolloverIOType value) {
        this.misdetails = value;
    }

    /**
     * Gets the value of the advices property.
     * 
     * @return
     *     possible object is
     *     {@link TxnAdvDtlsRolloverIOType }
     *     
     */
    public TxnAdvDtlsRolloverIOType getAdvices() {
        return advices;
    }

    /**
     * Sets the value of the advices property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnAdvDtlsRolloverIOType }
     *     
     */
    public void setAdvices(TxnAdvDtlsRolloverIOType value) {
        this.advices = value;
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
