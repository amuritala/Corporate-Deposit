
package com.techstack.corebanking.stub;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TaxDetailType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="TaxDetailType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="TAXRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BASAMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPEVT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Taxrule-Detail" type="{http://fcubs.ofss.com/service/FCUBSLDService}TaxRuleDetailType" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TaxDetailType", propOrder = {
    "taxrule",
    "basamttag",
    "compevt",
    "waiver",
    "taxruleDetail"
})
public class TaxDetailType {

    @XmlElement(name = "TAXRULE")
    protected String taxrule;
    @XmlElement(name = "BASAMTTAG")
    protected String basamttag;
    @XmlElement(name = "COMPEVT")
    protected String compevt;
    @XmlElement(name = "WAIVER")
    protected String waiver;
    @XmlElement(name = "Taxrule-Detail")
    protected List<TaxRuleDetailType> taxruleDetail;

    /**
     * Gets the value of the taxrule property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTAXRULE() {
        return taxrule;
    }

    /**
     * Sets the value of the taxrule property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTAXRULE(String value) {
        this.taxrule = value;
    }

    /**
     * Gets the value of the basamttag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBASAMTTAG() {
        return basamttag;
    }

    /**
     * Sets the value of the basamttag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBASAMTTAG(String value) {
        this.basamttag = value;
    }

    /**
     * Gets the value of the compevt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMPEVT() {
        return compevt;
    }

    /**
     * Sets the value of the compevt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMPEVT(String value) {
        this.compevt = value;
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
     * Gets the value of the taxruleDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the taxruleDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTaxruleDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TaxRuleDetailType }
     * 
     * 
     * @return
     *     The value of the taxruleDetail property.
     */
    public List<TaxRuleDetailType> getTaxruleDetail() {
        if (taxruleDetail == null) {
            taxruleDetail = new ArrayList<>();
        }
        return this.taxruleDetail;
    }

}
