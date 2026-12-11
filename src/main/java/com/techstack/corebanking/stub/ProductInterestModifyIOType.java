
package com.techstack.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProductInterest-Modify-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="ProductInterest-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="Interest-Components" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BASISAMNTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BASISAMNTCATG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATCDUSGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLMNTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STPAPPLICTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RESETTENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BRWLENDIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LVLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PREPMTMETD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MARGNBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MARGINAPPLICATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATECALCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACQREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHNGDRGAMNDMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHWNINCNTRTMAINSCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BLKAMTFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DEPORATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISCACCRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNENT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="COMPNENTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVNTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RULEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEGATIVE_INTEREST_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEGATIVE_CLASS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IS_NEGATIVE_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_BASE_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_INTERESTROLLOVER_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LASTRECENT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LASTRESET_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LOCKOUT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LOCKOUT_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RFR_LOOKBACK_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_LOOKBACK_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RFR_MARG_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_PAYMENTDELAY_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_PAYMENTDELAY_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RFR_PLAIN_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_PRINCIPAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_SPREAD_ADJ_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_RATE_COMPOUNDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_RATE_COMPOUNDING_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RFR_RATE_COMP_ROUND_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RFR_RATE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OBSERVATION_SHIFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DELAY_USE_CD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Interest-Ccy-Preferences" maxOccurs="unbounded">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="DEFRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MINRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MAXRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DFLTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MINSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MAXSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DENOMBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BAS366" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NOOFINTPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PRPMTRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RFR_LOCKOUT_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RFR_LOOKBACK_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RFR_PAYMENTDELAY_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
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
@XmlType(name = "ProductInterest-Modify-IO-Type", propOrder = {
    "interestComponents"
})
public class ProductInterestModifyIOType {

    @XmlElement(name = "Interest-Components", required = true)
    protected List<ProductInterestModifyIOType.InterestComponents> interestComponents;

    /**
     * Gets the value of the interestComponents property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the interestComponents property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInterestComponents().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductInterestModifyIOType.InterestComponents }
     * 
     * 
     * @return
     *     The value of the interestComponents property.
     */
    public List<ProductInterestModifyIOType.InterestComponents> getInterestComponents() {
        if (interestComponents == null) {
            interestComponents = new ArrayList<>();
        }
        return this.interestComponents;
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
     *         <element name="BASISAMNTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BASISAMNTCATG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATCDUSGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLMNTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STPAPPLICTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RESETTENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BRWLENDIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LVLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PREPMTMETD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MARGNBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MARGINAPPLICATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATECALCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACQREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHNGDRGAMNDMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHWNINCNTRTMAINSCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BLKAMTFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DEPORATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISCACCRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNENT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="COMPNENTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVNTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RULEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEGATIVE_INTEREST_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEGATIVE_CLASS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IS_NEGATIVE_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_BASE_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_INTERESTROLLOVER_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LASTRECENT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LASTRESET_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LOCKOUT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LOCKOUT_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RFR_LOOKBACK_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_LOOKBACK_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RFR_MARG_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_PAYMENTDELAY_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_PAYMENTDELAY_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RFR_PLAIN_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_PRINCIPAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_SPREAD_ADJ_COMP_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_RATE_COMPOUNDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_RATE_COMPOUNDING_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RFR_RATE_COMP_ROUND_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RFR_RATE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OBSERVATION_SHIFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DELAY_USE_CD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Interest-Ccy-Preferences" maxOccurs="unbounded">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="DEFRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MINRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MAXRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DFLTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MINSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MAXSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DENOMBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BAS366" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="NOOFINTPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PRPMTRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RFR_LOCKOUT_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RFR_LOOKBACK_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RFR_PAYMENTDELAY_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "basisamnttyp",
        "basisamntcatg",
        "ratcdusge",
        "rattyp",
        "ratcd",
        "settlmntccy",
        "stpappliction",
        "resettenor",
        "brwlendind",
        "lvlno",
        "prepmtmetd",
        "propreqd",
        "margnbasis",
        "marginapplication",
        "ratecalctyp",
        "acqreqd",
        "chngdrgamndmnt",
        "shwnincntrtmainscr",
        "blkamtflg",
        "deporatecd",
        "discaccrapp",
        "unit",
        "nounit",
        "evnt",
        "compnent",
        "compnentdesc",
        "rule",
        "coltyp",
        "evntdesc",
        "ruledesc",
        "negativeinterestallowed",
        "negativeclasscode",
        "isnegativecomponent",
        "rfrbasecompmeth",
        "rfrinterestrollovermethod",
        "rfrlastrecentmethod",
        "rfrlastresetmethod",
        "rfrlockoutmethod",
        "rfrlockoutmethoddays",
        "rfrlookbackmethod",
        "rfrlookbackmethoddays",
        "rfrmargcompmeth",
        "rfrmethod",
        "rfrpaymentdelaymethod",
        "rfrpaymentdelaymethoddays",
        "rfrplainmethod",
        "rfrprincipal",
        "rfrspreadadjcompmeth",
        "rfrratecompounding",
        "rfrcomponent",
        "rfrratecompoundingmethod",
        "rfrratecomproundunit",
        "rfrratetype",
        "observationshift",
        "paymentdelayusecd",
        "interestCcyPreferences"
    })
    public static class InterestComponents {

        @XmlElement(name = "BASISAMNTTYP")
        protected String basisamnttyp;
        @XmlElement(name = "BASISAMNTCATG")
        protected String basisamntcatg;
        @XmlElement(name = "RATCDUSGE")
        protected String ratcdusge;
        @XmlElement(name = "RATTYP")
        protected String rattyp;
        @XmlElement(name = "RATCD")
        protected String ratcd;
        @XmlElement(name = "SETTLMNTCCY")
        protected String settlmntccy;
        @XmlElement(name = "STPAPPLICTION")
        protected String stpappliction;
        @XmlElement(name = "RESETTENOR")
        protected BigDecimal resettenor;
        @XmlElement(name = "BRWLENDIND")
        protected String brwlendind;
        @XmlElement(name = "LVLNO")
        protected BigDecimal lvlno;
        @XmlElement(name = "PREPMTMETD")
        protected String prepmtmetd;
        @XmlElement(name = "PROPREQD")
        protected String propreqd;
        @XmlElement(name = "MARGNBASIS")
        protected String margnbasis;
        @XmlElement(name = "MARGINAPPLICATION")
        protected String marginapplication;
        @XmlElement(name = "RATECALCTYP")
        protected String ratecalctyp;
        @XmlElement(name = "ACQREQD")
        protected String acqreqd;
        @XmlElement(name = "CHNGDRGAMNDMNT")
        protected String chngdrgamndmnt;
        @XmlElement(name = "SHWNINCNTRTMAINSCR")
        protected String shwnincntrtmainscr;
        @XmlElement(name = "BLKAMTFLG")
        protected String blkamtflg;
        @XmlElement(name = "DEPORATECD")
        protected String deporatecd;
        @XmlElement(name = "DISCACCRAPP")
        protected String discaccrapp;
        @XmlElement(name = "UNIT")
        protected String unit;
        @XmlElement(name = "NOUNIT")
        protected BigDecimal nounit;
        @XmlElement(name = "EVNT")
        protected String evnt;
        @XmlElement(name = "COMPNENT", required = true)
        protected String compnent;
        @XmlElement(name = "COMPNENTDESC")
        protected String compnentdesc;
        @XmlElement(name = "RULE")
        protected String rule;
        @XmlElement(name = "COLTYP")
        protected String coltyp;
        @XmlElement(name = "EVNTDESC")
        protected String evntdesc;
        @XmlElement(name = "RULEDESC")
        protected String ruledesc;
        @XmlElement(name = "NEGATIVE_INTEREST_ALLOWED")
        protected String negativeinterestallowed;
        @XmlElement(name = "NEGATIVE_CLASS_CODE")
        protected String negativeclasscode;
        @XmlElement(name = "IS_NEGATIVE_COMPONENT")
        protected String isnegativecomponent;
        @XmlElement(name = "RFR_BASE_COMP_METH")
        protected String rfrbasecompmeth;
        @XmlElement(name = "RFR_INTERESTROLLOVER_METHOD")
        protected String rfrinterestrollovermethod;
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
        @XmlElement(name = "RFR_PAYMENTDELAY_METHOD")
        protected String rfrpaymentdelaymethod;
        @XmlElement(name = "RFR_PAYMENTDELAY_METHOD_DAYS")
        protected BigDecimal rfrpaymentdelaymethoddays;
        @XmlElement(name = "RFR_PLAIN_METHOD")
        protected String rfrplainmethod;
        @XmlElement(name = "RFR_PRINCIPAL")
        protected String rfrprincipal;
        @XmlElement(name = "RFR_SPREAD_ADJ_COMP_METH")
        protected String rfrspreadadjcompmeth;
        @XmlElement(name = "RFR_RATE_COMPOUNDING")
        protected String rfrratecompounding;
        @XmlElement(name = "RFR_COMPONENT")
        protected String rfrcomponent;
        @XmlElement(name = "RFR_RATE_COMPOUNDING_METHOD")
        protected String rfrratecompoundingmethod;
        @XmlElement(name = "RFR_RATE_COMP_ROUND_UNIT")
        protected BigDecimal rfrratecomproundunit;
        @XmlElement(name = "RFR_RATE_TYPE")
        protected String rfrratetype;
        @XmlElement(name = "OBSERVATION_SHIFT")
        protected String observationshift;
        @XmlElement(name = "PAYMENT_DELAY_USE_CD")
        protected String paymentdelayusecd;
        @XmlElement(name = "Interest-Ccy-Preferences", required = true)
        protected List<ProductInterestModifyIOType.InterestComponents.InterestCcyPreferences> interestCcyPreferences;

        /**
         * Gets the value of the basisamnttyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASISAMNTTYP() {
            return basisamnttyp;
        }

        /**
         * Sets the value of the basisamnttyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASISAMNTTYP(String value) {
            this.basisamnttyp = value;
        }

        /**
         * Gets the value of the basisamntcatg property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASISAMNTCATG() {
            return basisamntcatg;
        }

        /**
         * Sets the value of the basisamntcatg property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASISAMNTCATG(String value) {
            this.basisamntcatg = value;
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
         * Gets the value of the rattyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATTYP() {
            return rattyp;
        }

        /**
         * Sets the value of the rattyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATTYP(String value) {
            this.rattyp = value;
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
         * Gets the value of the settlmntccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLMNTCCY() {
            return settlmntccy;
        }

        /**
         * Sets the value of the settlmntccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLMNTCCY(String value) {
            this.settlmntccy = value;
        }

        /**
         * Gets the value of the stpappliction property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTPAPPLICTION() {
            return stpappliction;
        }

        /**
         * Sets the value of the stpappliction property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTPAPPLICTION(String value) {
            this.stpappliction = value;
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
         * Gets the value of the brwlendind property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRWLENDIND() {
            return brwlendind;
        }

        /**
         * Sets the value of the brwlendind property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRWLENDIND(String value) {
            this.brwlendind = value;
        }

        /**
         * Gets the value of the lvlno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLVLNO() {
            return lvlno;
        }

        /**
         * Sets the value of the lvlno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLVLNO(BigDecimal value) {
            this.lvlno = value;
        }

        /**
         * Gets the value of the prepmtmetd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPREPMTMETD() {
            return prepmtmetd;
        }

        /**
         * Sets the value of the prepmtmetd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPREPMTMETD(String value) {
            this.prepmtmetd = value;
        }

        /**
         * Gets the value of the propreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPREQD() {
            return propreqd;
        }

        /**
         * Sets the value of the propreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPREQD(String value) {
            this.propreqd = value;
        }

        /**
         * Gets the value of the margnbasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMARGNBASIS() {
            return margnbasis;
        }

        /**
         * Sets the value of the margnbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMARGNBASIS(String value) {
            this.margnbasis = value;
        }

        /**
         * Gets the value of the marginapplication property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMARGINAPPLICATION() {
            return marginapplication;
        }

        /**
         * Sets the value of the marginapplication property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMARGINAPPLICATION(String value) {
            this.marginapplication = value;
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
         * Gets the value of the acqreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACQREQD() {
            return acqreqd;
        }

        /**
         * Sets the value of the acqreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACQREQD(String value) {
            this.acqreqd = value;
        }

        /**
         * Gets the value of the chngdrgamndmnt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHNGDRGAMNDMNT() {
            return chngdrgamndmnt;
        }

        /**
         * Sets the value of the chngdrgamndmnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHNGDRGAMNDMNT(String value) {
            this.chngdrgamndmnt = value;
        }

        /**
         * Gets the value of the shwnincntrtmainscr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHWNINCNTRTMAINSCR() {
            return shwnincntrtmainscr;
        }

        /**
         * Sets the value of the shwnincntrtmainscr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHWNINCNTRTMAINSCR(String value) {
            this.shwnincntrtmainscr = value;
        }

        /**
         * Gets the value of the blkamtflg property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBLKAMTFLG() {
            return blkamtflg;
        }

        /**
         * Sets the value of the blkamtflg property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBLKAMTFLG(String value) {
            this.blkamtflg = value;
        }

        /**
         * Gets the value of the deporatecd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEPORATECD() {
            return deporatecd;
        }

        /**
         * Sets the value of the deporatecd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEPORATECD(String value) {
            this.deporatecd = value;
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
         * Gets the value of the nounit property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOUNIT() {
            return nounit;
        }

        /**
         * Sets the value of the nounit property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOUNIT(BigDecimal value) {
            this.nounit = value;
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
         * Gets the value of the compnent property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNENT() {
            return compnent;
        }

        /**
         * Sets the value of the compnent property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNENT(String value) {
            this.compnent = value;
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
         * Gets the value of the coltyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOLTYP() {
            return coltyp;
        }

        /**
         * Sets the value of the coltyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOLTYP(String value) {
            this.coltyp = value;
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
         * Gets the value of the ruledesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRULEDESC() {
            return ruledesc;
        }

        /**
         * Sets the value of the ruledesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRULEDESC(String value) {
            this.ruledesc = value;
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
         * Gets the value of the negativeclasscode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGATIVECLASSCODE() {
            return negativeclasscode;
        }

        /**
         * Sets the value of the negativeclasscode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGATIVECLASSCODE(String value) {
            this.negativeclasscode = value;
        }

        /**
         * Gets the value of the isnegativecomponent property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISNEGATIVECOMPONENT() {
            return isnegativecomponent;
        }

        /**
         * Sets the value of the isnegativecomponent property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISNEGATIVECOMPONENT(String value) {
            this.isnegativecomponent = value;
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
         * Gets the value of the rfrinterestrollovermethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRINTERESTROLLOVERMETHOD() {
            return rfrinterestrollovermethod;
        }

        /**
         * Sets the value of the rfrinterestrollovermethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRINTERESTROLLOVERMETHOD(String value) {
            this.rfrinterestrollovermethod = value;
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
         * Gets the value of the rfrprincipal property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRFRPRINCIPAL() {
            return rfrprincipal;
        }

        /**
         * Sets the value of the rfrprincipal property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRFRPRINCIPAL(String value) {
            this.rfrprincipal = value;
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

        /**
         * Gets the value of the interestCcyPreferences property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the interestCcyPreferences property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getInterestCcyPreferences().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductInterestModifyIOType.InterestComponents.InterestCcyPreferences }
         * 
         * 
         * @return
         *     The value of the interestCcyPreferences property.
         */
        public List<ProductInterestModifyIOType.InterestComponents.InterestCcyPreferences> getInterestCcyPreferences() {
            if (interestCcyPreferences == null) {
                interestCcyPreferences = new ArrayList<>();
            }
            return this.interestCcyPreferences;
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
         *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="DEFRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="MINRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="MAXRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DFLTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="MINSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="MAXSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DENOMBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BAS366" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="NOOFINTPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PRPMTRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RFR_LOCKOUT_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RFR_LOOKBACK_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RFR_PAYMENTDELAY_METHOD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "ccy",
            "defrat",
            "minrate",
            "maxrat",
            "dfltsprd",
            "minsprd",
            "maxsprd",
            "intbasis",
            "denombasis",
            "bas366",
            "noofintprd",
            "prpmtrt",
            "comp",
            "rfrlockoutmethoddays",
            "rfrlookbackmethoddays",
            "rfrpaymentdelaymethoddays"
        })
        public static class InterestCcyPreferences {

            @XmlElement(name = "CCY", required = true)
            protected String ccy;
            @XmlElement(name = "DEFRAT")
            protected BigDecimal defrat;
            @XmlElement(name = "MINRATE")
            protected BigDecimal minrate;
            @XmlElement(name = "MAXRAT")
            protected BigDecimal maxrat;
            @XmlElement(name = "DFLTSPRD")
            protected BigDecimal dfltsprd;
            @XmlElement(name = "MINSPRD")
            protected BigDecimal minsprd;
            @XmlElement(name = "MAXSPRD")
            protected BigDecimal maxsprd;
            @XmlElement(name = "INTBASIS")
            protected BigDecimal intbasis;
            @XmlElement(name = "DENOMBASIS")
            protected String denombasis;
            @XmlElement(name = "BAS366")
            protected String bas366;
            @XmlElement(name = "NOOFINTPRD")
            protected BigDecimal noofintprd;
            @XmlElement(name = "PRPMTRT")
            protected BigDecimal prpmtrt;
            @XmlElement(name = "COMP")
            protected String comp;
            @XmlElement(name = "RFR_LOCKOUT_METHOD_DAYS")
            protected BigDecimal rfrlockoutmethoddays;
            @XmlElement(name = "RFR_LOOKBACK_METHOD_DAYS")
            protected BigDecimal rfrlookbackmethoddays;
            @XmlElement(name = "RFR_PAYMENTDELAY_METHOD_DAYS")
            protected BigDecimal rfrpaymentdelaymethoddays;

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
             * Gets the value of the defrat property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDEFRAT() {
                return defrat;
            }

            /**
             * Sets the value of the defrat property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDEFRAT(BigDecimal value) {
                this.defrat = value;
            }

            /**
             * Gets the value of the minrate property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMINRATE() {
                return minrate;
            }

            /**
             * Sets the value of the minrate property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMINRATE(BigDecimal value) {
                this.minrate = value;
            }

            /**
             * Gets the value of the maxrat property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMAXRAT() {
                return maxrat;
            }

            /**
             * Sets the value of the maxrat property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMAXRAT(BigDecimal value) {
                this.maxrat = value;
            }

            /**
             * Gets the value of the dfltsprd property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDFLTSPRD() {
                return dfltsprd;
            }

            /**
             * Sets the value of the dfltsprd property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDFLTSPRD(BigDecimal value) {
                this.dfltsprd = value;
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
             * Gets the value of the denombasis property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDENOMBASIS() {
                return denombasis;
            }

            /**
             * Sets the value of the denombasis property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDENOMBASIS(String value) {
                this.denombasis = value;
            }

            /**
             * Gets the value of the bas366 property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBAS366() {
                return bas366;
            }

            /**
             * Sets the value of the bas366 property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBAS366(String value) {
                this.bas366 = value;
            }

            /**
             * Gets the value of the noofintprd property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNOOFINTPRD() {
                return noofintprd;
            }

            /**
             * Sets the value of the noofintprd property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNOOFINTPRD(BigDecimal value) {
                this.noofintprd = value;
            }

            /**
             * Gets the value of the prpmtrt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPRPMTRT() {
                return prpmtrt;
            }

            /**
             * Sets the value of the prpmtrt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPRPMTRT(BigDecimal value) {
                this.prpmtrt = value;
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

        }

    }

}
