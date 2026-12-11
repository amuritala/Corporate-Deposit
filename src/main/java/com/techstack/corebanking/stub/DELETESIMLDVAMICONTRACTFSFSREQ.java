
package com.techstack.corebanking.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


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
 *         <element name="FCUBS_HEADER" type="{http://fcubs.ofss.com/service/FCUBSLDService}FCUBS_HEADERType"/>
 *         <element name="FCUBS_BODY">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="Ldtbs-Contract-Master-Full" type="{http://fcubs.ofss.com/service/FCUBSLDService}SIMLDVamiContract-Full-Type"/>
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
    "fcubsheader",
    "fcubsbody"
})
@XmlRootElement(name = "DELETESIMLDVAMICONTRACT_FSFS_REQ")
public class DELETESIMLDVAMICONTRACTFSFSREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected DELETESIMLDVAMICONTRACTFSFSREQ.FCUBSBODY fcubsbody;

    /**
     * Gets the value of the fcubsheader property.
     * 
     * @return
     *     possible object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public FCUBSHEADERType getFCUBSHEADER() {
        return fcubsheader;
    }

    /**
     * Sets the value of the fcubsheader property.
     * 
     * @param value
     *     allowed object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public void setFCUBSHEADER(FCUBSHEADERType value) {
        this.fcubsheader = value;
    }

    /**
     * Gets the value of the fcubsbody property.
     * 
     * @return
     *     possible object is
     *     {@link DELETESIMLDVAMICONTRACTFSFSREQ.FCUBSBODY }
     *     
     */
    public DELETESIMLDVAMICONTRACTFSFSREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Sets the value of the fcubsbody property.
     * 
     * @param value
     *     allowed object is
     *     {@link DELETESIMLDVAMICONTRACTFSFSREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(DELETESIMLDVAMICONTRACTFSFSREQ.FCUBSBODY value) {
        this.fcubsbody = value;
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
     *         <element name="Ldtbs-Contract-Master-Full" type="{http://fcubs.ofss.com/service/FCUBSLDService}SIMLDVamiContract-Full-Type"/>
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
        "ldtbsContractMasterFull"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Ldtbs-Contract-Master-Full", required = true)
        protected SIMLDVamiContractFullType ldtbsContractMasterFull;

        /**
         * Gets the value of the ldtbsContractMasterFull property.
         * 
         * @return
         *     possible object is
         *     {@link SIMLDVamiContractFullType }
         *     
         */
        public SIMLDVamiContractFullType getLdtbsContractMasterFull() {
            return ldtbsContractMasterFull;
        }

        /**
         * Sets the value of the ldtbsContractMasterFull property.
         * 
         * @param value
         *     allowed object is
         *     {@link SIMLDVamiContractFullType }
         *     
         */
        public void setLdtbsContractMasterFull(SIMLDVamiContractFullType value) {
            this.ldtbsContractMasterFull = value;
        }

    }

}
