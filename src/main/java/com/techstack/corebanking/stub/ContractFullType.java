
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
 * <p>Java class for Contract-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="Contract-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="VERSIONNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BRNCDE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRODUCTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMENTMETHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLOVERALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USER_REFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTOMERNUM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ORIGINALSTARTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="UNCOVEREDAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CLUSTERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTICEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CLUSTERSIZE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BOOKINGDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="VALUEDATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="MATURITYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MATURITYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NOTICEDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ICCFSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLEMENTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TAXSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BROKERAGESTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CREDITLINE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXTSCHEME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLOVERCOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="USERDEFINEDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CPARTYCONFIRMSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BASEINDEXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAINCOMPRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAINCOMPAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAINCOMPRATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAINCOMPSPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CHARGESTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DFLTSETTLECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DBTACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DBTBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRSETLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANSTMTCYCLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANSTMTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATEMENTDAY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CUSTMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BOTHDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PARENTCONREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ASSIGNEDCONTRACT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SYNDICATIONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BORROWERLEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRAWDOWNNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INTROLLEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TRANCHEREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAXDRAWDOWNAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="APY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MULTIPLECIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RISKFREEEXPAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXPOSURECATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTOPROVREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANNUITYLOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTPERIODBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALLOWPREPAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACTDERIVEDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROVCCYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USER_INPUT_MAT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="INTERNALSWAPREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BILLINGNOTICEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LASTAVAILABLEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ADMINID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CASCADEPARTICIPATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLEMENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PARENTCONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLOVERINDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="LATVERNOCC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AUTHSTATCC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTCCYCC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STOPDTCC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="FLDSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCDCC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDTPCC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCDCP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCTDESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODUCP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDTYPCP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDLPM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PMNTMTHDLPM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDTYP_LPM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACTREFNOCB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="OUTSTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONTREFUI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VERNOUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRACCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCDESC1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDSCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONREFNOLOG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DEPOSIT_UISMST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMITMENT_UISMST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCOUNT_UISMST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UNCOVERDAMT_UISMST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Ldtbs-Contract-Schedules" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCHEDULETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STARTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NOOFSCHEDULES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BASEINDEXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LCY_EQVT_FOR_INDEX_LOANS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ldtbs-Contract-Roll-Int-Rates" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SPLITNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ldtbs-Contract-Preference" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERSIONNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="HOLIDAYCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IGNOREHOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMORTISATIONTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQBACKVALUEDSCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQUIDATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVOLVINGCOMMITMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DEDUCTTAXONCAPITALISATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVEACROSSMONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CASCADESCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STATUSCONTROL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERIFYFUNDSFORPRINCIPAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOTCREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAYMONTHSFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACTSCHEDULETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERIFYFUNDSFORINTEREST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERIFYFUNDSFORPENALTYAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRACKRECEIVABLEMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRACKRECEIVABLEALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCHEDULEMOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTIALPAYMENTMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="USERDEFINEDSCHED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRSAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SGEN_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DEMANDBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVEPAYMENTSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVEREVISIONSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVECOMMREDNSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVEDISBURSESCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUNDINGREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCYROUNDRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCYDECIMALS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CCYROUNDUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RVNCONSIDERBRANCHHOLIDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MCONSIDERBRANCHHOLIDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONSIDERBRANCHHOLIDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APLYFACLTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLYCONTRACTHOLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLYLOCALHOLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHKRATECODECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSCHCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSCHAPPLYFACILITYHOLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSCHAPPLYCONTRACTHOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSCHAPPLYLOCALHOLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAXINTPAYPERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXRATEREVPERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXT_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ldtbs-Contract-Rollover" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="APPLCHGONROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEWCOMPONENTSALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRTSPAMTAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MATURITYDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRAWDOWNSCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ROLLBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ROLLINSTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERSIONNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SPROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MODETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MATURITYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MATURITYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NOTICEDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPDATEUTILISATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLTAXONROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ICCFROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQUIDATEODSCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCHEDULEBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACTREFUI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MECHANISM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVERMETHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Schedule-Summary" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CCYAMTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOTAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SUBAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PAYDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="Schedule-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUBAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="BVADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PAY_RECEIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Schedule-Settlements" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CCYSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCTSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRNACCTSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LCYEQUIVSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Schedule-Dates" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="DTOFCHNG" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EVNTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Schedule-Hist-Summary" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CCYAMTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOTAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Schedule-Hist-Detail" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CCYAMTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Mstbs-Dly-Msg-Out" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MODULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Effective-Int-Rate" type="{http://fcubs.ofss.com/service/FCUBSLDService}Dactrtrt-Full-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnSetlDtls-Full-Type" minOccurs="0"/>
 *         <element name="Intrest" type="{http://fcubs.ofss.com/service/FCUBSLDService}Cfctrihg-Full-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnChgDtls-Full-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnTax-Full-Type" minOccurs="0"/>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnMIS-Full-Type" minOccurs="0"/>
 *         <element name="Advices" type="{http://fcubs.ofss.com/service/FCUBSLDService}TxnAdvDtls-Full-Type" minOccurs="0"/>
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
@XmlType(name = "Contract-Full-Type", propOrder = {
    "versionno",
    "eventseqno",
    "brncde",
    "prodcd",
    "producttype",
    "module",
    "paymentmethod",
    "rolloverallowed",
    "userrefno",
    "customernum",
    "currency",
    "amount",
    "lcyamount",
    "originalstartdate",
    "uncoveredamount",
    "clusterid",
    "noticedate",
    "clustersize",
    "bookingdate",
    "valuedate",
    "maturitytype",
    "maturitydate",
    "noticedays",
    "remarks",
    "maincomp",
    "cracc",
    "crbrn",
    "iccfstatus",
    "settlementstatus",
    "taxstatus",
    "brokeragestatus",
    "tenor",
    "creditline",
    "txtscheme",
    "rollovercount",
    "userdefinedstatus",
    "contractstatus",
    "cpartyconfirmstatus",
    "baseindexrate",
    "amtsttlacy",
    "maincomprate",
    "maincompamount",
    "maincompratecode",
    "maincompspread",
    "chargestatus",
    "extrefno",
    "dfltsettleccy",
    "dbtacc",
    "dbtbrn",
    "drsetlccy",
    "loanstmtcycle",
    "loanstmttype",
    "statementday",
    "custmargin",
    "bothdays",
    "parentconref",
    "assignedcontract",
    "syndicationrefno",
    "borrowerleg",
    "drawdownno",
    "introlledamt",
    "trancherefno",
    "maxdrawdownamount",
    "apy",
    "multiplecif",
    "riskfreeexpamount",
    "exposurecategory",
    "autoprovreqd",
    "annuityloan",
    "intperiodbasis",
    "allowprepay",
    "contractderivedstatus",
    "provccytype",
    "userinputmatdate",
    "internalswaprefno",
    "billingnoticedays",
    "lastavailabledate",
    "adminid",
    "cascadeparticipation",
    "settlementseqno",
    "parentcontractrefno",
    "rolloverindicator",
    "contrefno",
    "latvernocc",
    "authstatcc",
    "contccycc",
    "exrefno",
    "stopdtcc",
    "fldsource",
    "prdcdcc",
    "prdtpcc",
    "prdcdcp",
    "productdescription",
    "moducp",
    "prdtypcp",
    "prdlpm",
    "pmntmthdlpm",
    "prdtyplpm",
    "contractrefnocb",
    "outstamt",
    "contrefui",
    "vernoui",
    "custname",
    "craccdesc",
    "draccdesc1",
    "prdschtyp",
    "chkr",
    "chkdttime",
    "txnstat",
    "authstat",
    "conrefnolog",
    "mker",
    "makdttime",
    "deposituismst",
    "commitmentuismst",
    "accountuismst",
    "uncoverdamtuismst",
    "ldtbsContractSchedules",
    "ldtbsContractRollIntRates",
    "ldtbsContractPreference",
    "ldtbsContractRollover",
    "scheduleSummary",
    "scheduleDates",
    "scheduleHistSummary",
    "mstbsDlyMsgOut",
    "effectiveIntRate",
    "settlements",
    "intrest",
    "charges",
    "taxes",
    "misdetails",
    "advices",
    "txnudfdetails"
})
public class ContractFullType {

    @XmlElement(name = "VERSIONNO")
    protected BigDecimal versionno;
    @XmlElement(name = "EVENTSEQNO")
    protected BigDecimal eventseqno;
    @XmlElement(name = "BRNCDE")
    protected String brncde;
    @XmlElement(name = "PRODCD", required = true)
    protected String prodcd;
    @XmlElement(name = "PRODUCTTYPE")
    protected String producttype;
    @XmlElement(name = "MODULE")
    protected String module;
    @XmlElement(name = "PAYMENTMETHOD")
    protected String paymentmethod;
    @XmlElement(name = "ROLLOVERALLOWED")
    protected String rolloverallowed;
    @XmlElement(name = "USER_REFNO")
    protected String userrefno;
    @XmlElement(name = "CUSTOMERNUM", required = true)
    protected String customernum;
    @XmlElement(name = "CURRENCY", required = true)
    protected String currency;
    @XmlElement(name = "AMOUNT", required = true)
    protected BigDecimal amount;
    @XmlElement(name = "LCYAMOUNT")
    protected BigDecimal lcyamount;
    @XmlElement(name = "ORIGINALSTARTDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar originalstartdate;
    @XmlElement(name = "UNCOVEREDAMOUNT")
    protected BigDecimal uncoveredamount;
    @XmlElement(name = "CLUSTERID")
    protected String clusterid;
    @XmlElement(name = "NOTICEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar noticedate;
    @XmlElement(name = "CLUSTERSIZE")
    protected BigDecimal clustersize;
    @XmlElement(name = "BOOKINGDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookingdate;
    @XmlElement(name = "VALUEDATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valuedate;
    @XmlElement(name = "MATURITYTYPE")
    protected String maturitytype;
    @XmlElement(name = "MATURITYDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar maturitydate;
    @XmlElement(name = "NOTICEDAYS")
    protected String noticedays;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "MAINCOMP")
    protected String maincomp;
    @XmlElement(name = "CRACC")
    protected String cracc;
    @XmlElement(name = "CRBRN")
    protected String crbrn;
    @XmlElement(name = "ICCFSTATUS")
    protected String iccfstatus;
    @XmlElement(name = "SETTLEMENTSTATUS")
    protected String settlementstatus;
    @XmlElement(name = "TAXSTATUS")
    protected String taxstatus;
    @XmlElement(name = "BROKERAGESTATUS")
    protected String brokeragestatus;
    @XmlElement(name = "TENOR")
    protected BigDecimal tenor;
    @XmlElement(name = "CREDITLINE")
    protected String creditline;
    @XmlElement(name = "TXTSCHEME")
    protected String txtscheme;
    @XmlElement(name = "ROLLOVERCOUNT")
    protected BigDecimal rollovercount;
    @XmlElement(name = "USERDEFINEDSTATUS")
    protected String userdefinedstatus;
    @XmlElement(name = "CONTRACTSTATUS")
    protected String contractstatus;
    @XmlElement(name = "CPARTYCONFIRMSTATUS")
    protected String cpartyconfirmstatus;
    @XmlElement(name = "BASEINDEXRATE")
    protected BigDecimal baseindexrate;
    @XmlElement(name = "AMTSTTLACY")
    protected BigDecimal amtsttlacy;
    @XmlElement(name = "MAINCOMPRATE")
    protected BigDecimal maincomprate;
    @XmlElement(name = "MAINCOMPAMOUNT")
    protected BigDecimal maincompamount;
    @XmlElement(name = "MAINCOMPRATECODE")
    protected String maincompratecode;
    @XmlElement(name = "MAINCOMPSPREAD")
    protected BigDecimal maincompspread;
    @XmlElement(name = "CHARGESTATUS")
    protected String chargestatus;
    @XmlElement(name = "EXT_REF_NO")
    protected String extrefno;
    @XmlElement(name = "DFLTSETTLECCY")
    protected String dfltsettleccy;
    @XmlElement(name = "DBTACC")
    protected String dbtacc;
    @XmlElement(name = "DBTBRN")
    protected String dbtbrn;
    @XmlElement(name = "DRSETLCCY")
    protected String drsetlccy;
    @XmlElement(name = "LOANSTMTCYCLE")
    protected String loanstmtcycle;
    @XmlElement(name = "LOANSTMTTYPE")
    protected String loanstmttype;
    @XmlElement(name = "STATEMENTDAY")
    protected BigDecimal statementday;
    @XmlElement(name = "CUSTMARGIN")
    protected BigDecimal custmargin;
    @XmlElement(name = "BOTHDAYS")
    protected String bothdays;
    @XmlElement(name = "PARENTCONREF")
    protected String parentconref;
    @XmlElement(name = "ASSIGNEDCONTRACT")
    protected String assignedcontract;
    @XmlElement(name = "SYNDICATIONREFNO")
    protected String syndicationrefno;
    @XmlElement(name = "BORROWERLEG")
    protected String borrowerleg;
    @XmlElement(name = "DRAWDOWNNO")
    protected BigDecimal drawdownno;
    @XmlElement(name = "INTROLLEDAMT")
    protected BigDecimal introlledamt;
    @XmlElement(name = "TRANCHEREFNO")
    protected String trancherefno;
    @XmlElement(name = "MAXDRAWDOWNAMOUNT")
    protected BigDecimal maxdrawdownamount;
    @XmlElement(name = "APY")
    protected BigDecimal apy;
    @XmlElement(name = "MULTIPLECIF")
    protected String multiplecif;
    @XmlElement(name = "RISKFREEEXPAMOUNT")
    protected BigDecimal riskfreeexpamount;
    @XmlElement(name = "EXPOSURECATEGORY")
    protected String exposurecategory;
    @XmlElement(name = "AUTOPROVREQD")
    protected String autoprovreqd;
    @XmlElement(name = "ANNUITYLOAN")
    protected String annuityloan;
    @XmlElement(name = "INTPERIODBASIS")
    protected String intperiodbasis;
    @XmlElement(name = "ALLOWPREPAY")
    protected String allowprepay;
    @XmlElement(name = "CONTRACTDERIVEDSTATUS")
    protected String contractderivedstatus;
    @XmlElement(name = "PROVCCYTYPE")
    protected String provccytype;
    @XmlElement(name = "USER_INPUT_MAT_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar userinputmatdate;
    @XmlElement(name = "INTERNALSWAPREFNO")
    protected String internalswaprefno;
    @XmlElement(name = "BILLINGNOTICEDAYS")
    protected BigDecimal billingnoticedays;
    @XmlElement(name = "LASTAVAILABLEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastavailabledate;
    @XmlElement(name = "ADMINID")
    protected String adminid;
    @XmlElement(name = "CASCADEPARTICIPATION")
    protected String cascadeparticipation;
    @XmlElement(name = "SETTLEMENTSEQNO")
    protected BigDecimal settlementseqno;
    @XmlElement(name = "PARENTCONTRACTREFNO")
    protected String parentcontractrefno;
    @XmlElement(name = "ROLLOVERINDICATOR")
    protected String rolloverindicator;
    @XmlElement(name = "CONTREFNO", required = true)
    protected String contrefno;
    @XmlElement(name = "LATVERNOCC")
    protected BigDecimal latvernocc;
    @XmlElement(name = "AUTHSTATCC")
    protected String authstatcc;
    @XmlElement(name = "CONTCCYCC")
    protected String contccycc;
    @XmlElement(name = "EXREFNO")
    protected String exrefno;
    @XmlElement(name = "STOPDTCC")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar stopdtcc;
    @XmlElement(name = "FLDSOURCE")
    protected String fldsource;
    @XmlElement(name = "PRDCDCC")
    protected String prdcdcc;
    @XmlElement(name = "PRDTPCC")
    protected String prdtpcc;
    @XmlElement(name = "PRDCDCP")
    protected String prdcdcp;
    @XmlElement(name = "PRODUCTDESCRIPTION")
    protected String productdescription;
    @XmlElement(name = "MODUCP")
    protected String moducp;
    @XmlElement(name = "PRDTYPCP")
    protected String prdtypcp;
    @XmlElement(name = "PRDLPM")
    protected String prdlpm;
    @XmlElement(name = "PMNTMTHDLPM")
    protected String pmntmthdlpm;
    @XmlElement(name = "PRDTYP_LPM")
    protected String prdtyplpm;
    @XmlElement(name = "CONTRACTREFNOCB")
    protected String contractrefnocb;
    @XmlElement(name = "OUTSTAMT")
    protected BigDecimal outstamt;
    @XmlElement(name = "CONTREFUI")
    protected String contrefui;
    @XmlElement(name = "VERNOUI")
    protected BigDecimal vernoui;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "CRACCDESC")
    protected String craccdesc;
    @XmlElement(name = "DRACCDESC1")
    protected String draccdesc1;
    @XmlElement(name = "PRDSCHTYP")
    protected String prdschtyp;
    @XmlElement(name = "CHKR")
    protected String chkr;
    @XmlElement(name = "CHKDTTIME")
    protected String chkdttime;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "CONREFNOLOG")
    protected String conrefnolog;
    @XmlElement(name = "MKER")
    protected String mker;
    @XmlElement(name = "MAKDTTIME")
    protected String makdttime;
    @XmlElement(name = "DEPOSIT_UISMST")
    protected String deposituismst;
    @XmlElement(name = "COMMITMENT_UISMST")
    protected String commitmentuismst;
    @XmlElement(name = "ACCOUNT_UISMST")
    protected String accountuismst;
    @XmlElement(name = "UNCOVERDAMT_UISMST")
    protected BigDecimal uncoverdamtuismst;
    @XmlElement(name = "Ldtbs-Contract-Schedules")
    protected List<ContractFullType.LdtbsContractSchedules> ldtbsContractSchedules;
    @XmlElement(name = "Ldtbs-Contract-Roll-Int-Rates")
    protected List<ContractFullType.LdtbsContractRollIntRates> ldtbsContractRollIntRates;
    @XmlElement(name = "Ldtbs-Contract-Preference")
    protected ContractFullType.LdtbsContractPreference ldtbsContractPreference;
    @XmlElement(name = "Ldtbs-Contract-Rollover")
    protected ContractFullType.LdtbsContractRollover ldtbsContractRollover;
    @XmlElement(name = "Schedule-Summary")
    protected List<ContractFullType.ScheduleSummary> scheduleSummary;
    @XmlElement(name = "Schedule-Dates")
    protected List<ContractFullType.ScheduleDates> scheduleDates;
    @XmlElement(name = "Schedule-Hist-Summary")
    protected List<ContractFullType.ScheduleHistSummary> scheduleHistSummary;
    @XmlElement(name = "Mstbs-Dly-Msg-Out")
    protected ContractFullType.MstbsDlyMsgOut mstbsDlyMsgOut;
    @XmlElement(name = "Effective-Int-Rate")
    protected DactrtrtFullType effectiveIntRate;
    @XmlElement(name = "Settlements")
    protected TxnSetlDtlsFullType settlements;
    @XmlElement(name = "Intrest")
    protected CfctrihgFullType intrest;
    @XmlElement(name = "Charges")
    protected TxnChgDtlsFullType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxFullType taxes;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;
    @XmlElement(name = "Advices")
    protected TxnAdvDtlsFullType advices;
    @XmlElement(name = "TXNUDFDETAILS")
    protected List<TXNUDFDETAILSType> txnudfdetails;

    /**
     * Gets the value of the versionno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVERSIONNO() {
        return versionno;
    }

    /**
     * Sets the value of the versionno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVERSIONNO(BigDecimal value) {
        this.versionno = value;
    }

    /**
     * Gets the value of the eventseqno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEVENTSEQNO() {
        return eventseqno;
    }

    /**
     * Sets the value of the eventseqno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEVENTSEQNO(BigDecimal value) {
        this.eventseqno = value;
    }

    /**
     * Gets the value of the brncde property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNCDE() {
        return brncde;
    }

    /**
     * Sets the value of the brncde property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNCDE(String value) {
        this.brncde = value;
    }

    /**
     * Gets the value of the prodcd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODCD() {
        return prodcd;
    }

    /**
     * Sets the value of the prodcd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODCD(String value) {
        this.prodcd = value;
    }

    /**
     * Gets the value of the producttype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTTYPE() {
        return producttype;
    }

    /**
     * Sets the value of the producttype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTTYPE(String value) {
        this.producttype = value;
    }

    /**
     * Gets the value of the module property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODULE() {
        return module;
    }

    /**
     * Sets the value of the module property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODULE(String value) {
        this.module = value;
    }

    /**
     * Gets the value of the paymentmethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMENTMETHOD() {
        return paymentmethod;
    }

    /**
     * Sets the value of the paymentmethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMENTMETHOD(String value) {
        this.paymentmethod = value;
    }

    /**
     * Gets the value of the rolloverallowed property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOVERALLOWED() {
        return rolloverallowed;
    }

    /**
     * Sets the value of the rolloverallowed property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOVERALLOWED(String value) {
        this.rolloverallowed = value;
    }

    /**
     * Gets the value of the userrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERREFNO() {
        return userrefno;
    }

    /**
     * Sets the value of the userrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERREFNO(String value) {
        this.userrefno = value;
    }

    /**
     * Gets the value of the customernum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERNUM() {
        return customernum;
    }

    /**
     * Sets the value of the customernum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERNUM(String value) {
        this.customernum = value;
    }

    /**
     * Gets the value of the currency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRENCY() {
        return currency;
    }

    /**
     * Sets the value of the currency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRENCY(String value) {
        this.currency = value;
    }

    /**
     * Gets the value of the amount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNT() {
        return amount;
    }

    /**
     * Sets the value of the amount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNT(BigDecimal value) {
        this.amount = value;
    }

    /**
     * Gets the value of the lcyamount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLCYAMOUNT() {
        return lcyamount;
    }

    /**
     * Sets the value of the lcyamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLCYAMOUNT(BigDecimal value) {
        this.lcyamount = value;
    }

    /**
     * Gets the value of the originalstartdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getORIGINALSTARTDATE() {
        return originalstartdate;
    }

    /**
     * Sets the value of the originalstartdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setORIGINALSTARTDATE(XMLGregorianCalendar value) {
        this.originalstartdate = value;
    }

    /**
     * Gets the value of the uncoveredamount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getUNCOVEREDAMOUNT() {
        return uncoveredamount;
    }

    /**
     * Sets the value of the uncoveredamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setUNCOVEREDAMOUNT(BigDecimal value) {
        this.uncoveredamount = value;
    }

    /**
     * Gets the value of the clusterid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLUSTERID() {
        return clusterid;
    }

    /**
     * Sets the value of the clusterid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLUSTERID(String value) {
        this.clusterid = value;
    }

    /**
     * Gets the value of the noticedate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNOTICEDATE() {
        return noticedate;
    }

    /**
     * Sets the value of the noticedate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNOTICEDATE(XMLGregorianCalendar value) {
        this.noticedate = value;
    }

    /**
     * Gets the value of the clustersize property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCLUSTERSIZE() {
        return clustersize;
    }

    /**
     * Sets the value of the clustersize property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCLUSTERSIZE(BigDecimal value) {
        this.clustersize = value;
    }

    /**
     * Gets the value of the bookingdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBOOKINGDATE() {
        return bookingdate;
    }

    /**
     * Sets the value of the bookingdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBOOKINGDATE(XMLGregorianCalendar value) {
        this.bookingdate = value;
    }

    /**
     * Gets the value of the valuedate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALUEDATE() {
        return valuedate;
    }

    /**
     * Sets the value of the valuedate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALUEDATE(XMLGregorianCalendar value) {
        this.valuedate = value;
    }

    /**
     * Gets the value of the maturitytype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMATURITYTYPE() {
        return maturitytype;
    }

    /**
     * Sets the value of the maturitytype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMATURITYTYPE(String value) {
        this.maturitytype = value;
    }

    /**
     * Gets the value of the maturitydate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMATURITYDATE() {
        return maturitydate;
    }

    /**
     * Sets the value of the maturitydate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMATURITYDATE(XMLGregorianCalendar value) {
        this.maturitydate = value;
    }

    /**
     * Gets the value of the noticedays property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTICEDAYS() {
        return noticedays;
    }

    /**
     * Sets the value of the noticedays property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTICEDAYS(String value) {
        this.noticedays = value;
    }

    /**
     * Gets the value of the remarks property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREMARKS() {
        return remarks;
    }

    /**
     * Sets the value of the remarks property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREMARKS(String value) {
        this.remarks = value;
    }

    /**
     * Gets the value of the maincomp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAINCOMP() {
        return maincomp;
    }

    /**
     * Sets the value of the maincomp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAINCOMP(String value) {
        this.maincomp = value;
    }

    /**
     * Gets the value of the cracc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRACC() {
        return cracc;
    }

    /**
     * Sets the value of the cracc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRACC(String value) {
        this.cracc = value;
    }

    /**
     * Gets the value of the crbrn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRBRN() {
        return crbrn;
    }

    /**
     * Sets the value of the crbrn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRBRN(String value) {
        this.crbrn = value;
    }

    /**
     * Gets the value of the iccfstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getICCFSTATUS() {
        return iccfstatus;
    }

    /**
     * Sets the value of the iccfstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setICCFSTATUS(String value) {
        this.iccfstatus = value;
    }

    /**
     * Gets the value of the settlementstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLEMENTSTATUS() {
        return settlementstatus;
    }

    /**
     * Sets the value of the settlementstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLEMENTSTATUS(String value) {
        this.settlementstatus = value;
    }

    /**
     * Gets the value of the taxstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTAXSTATUS() {
        return taxstatus;
    }

    /**
     * Sets the value of the taxstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTAXSTATUS(String value) {
        this.taxstatus = value;
    }

    /**
     * Gets the value of the brokeragestatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBROKERAGESTATUS() {
        return brokeragestatus;
    }

    /**
     * Sets the value of the brokeragestatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBROKERAGESTATUS(String value) {
        this.brokeragestatus = value;
    }

    /**
     * Gets the value of the tenor property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTENOR() {
        return tenor;
    }

    /**
     * Sets the value of the tenor property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTENOR(BigDecimal value) {
        this.tenor = value;
    }

    /**
     * Gets the value of the creditline property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCREDITLINE() {
        return creditline;
    }

    /**
     * Sets the value of the creditline property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCREDITLINE(String value) {
        this.creditline = value;
    }

    /**
     * Gets the value of the txtscheme property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXTSCHEME() {
        return txtscheme;
    }

    /**
     * Sets the value of the txtscheme property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXTSCHEME(String value) {
        this.txtscheme = value;
    }

    /**
     * Gets the value of the rollovercount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getROLLOVERCOUNT() {
        return rollovercount;
    }

    /**
     * Sets the value of the rollovercount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setROLLOVERCOUNT(BigDecimal value) {
        this.rollovercount = value;
    }

    /**
     * Gets the value of the userdefinedstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERDEFINEDSTATUS() {
        return userdefinedstatus;
    }

    /**
     * Sets the value of the userdefinedstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERDEFINEDSTATUS(String value) {
        this.userdefinedstatus = value;
    }

    /**
     * Gets the value of the contractstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTSTATUS() {
        return contractstatus;
    }

    /**
     * Sets the value of the contractstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTSTATUS(String value) {
        this.contractstatus = value;
    }

    /**
     * Gets the value of the cpartyconfirmstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPARTYCONFIRMSTATUS() {
        return cpartyconfirmstatus;
    }

    /**
     * Sets the value of the cpartyconfirmstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPARTYCONFIRMSTATUS(String value) {
        this.cpartyconfirmstatus = value;
    }

    /**
     * Gets the value of the baseindexrate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBASEINDEXRATE() {
        return baseindexrate;
    }

    /**
     * Sets the value of the baseindexrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBASEINDEXRATE(BigDecimal value) {
        this.baseindexrate = value;
    }

    /**
     * Gets the value of the amtsttlacy property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTSTTLACY() {
        return amtsttlacy;
    }

    /**
     * Sets the value of the amtsttlacy property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTSTTLACY(BigDecimal value) {
        this.amtsttlacy = value;
    }

    /**
     * Gets the value of the maincomprate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAINCOMPRATE() {
        return maincomprate;
    }

    /**
     * Sets the value of the maincomprate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAINCOMPRATE(BigDecimal value) {
        this.maincomprate = value;
    }

    /**
     * Gets the value of the maincompamount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAINCOMPAMOUNT() {
        return maincompamount;
    }

    /**
     * Sets the value of the maincompamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAINCOMPAMOUNT(BigDecimal value) {
        this.maincompamount = value;
    }

    /**
     * Gets the value of the maincompratecode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAINCOMPRATECODE() {
        return maincompratecode;
    }

    /**
     * Sets the value of the maincompratecode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAINCOMPRATECODE(String value) {
        this.maincompratecode = value;
    }

    /**
     * Gets the value of the maincompspread property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAINCOMPSPREAD() {
        return maincompspread;
    }

    /**
     * Sets the value of the maincompspread property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAINCOMPSPREAD(BigDecimal value) {
        this.maincompspread = value;
    }

    /**
     * Gets the value of the chargestatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHARGESTATUS() {
        return chargestatus;
    }

    /**
     * Sets the value of the chargestatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHARGESTATUS(String value) {
        this.chargestatus = value;
    }

    /**
     * Gets the value of the extrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTREFNO() {
        return extrefno;
    }

    /**
     * Sets the value of the extrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTREFNO(String value) {
        this.extrefno = value;
    }

    /**
     * Gets the value of the dfltsettleccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDFLTSETTLECCY() {
        return dfltsettleccy;
    }

    /**
     * Sets the value of the dfltsettleccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDFLTSETTLECCY(String value) {
        this.dfltsettleccy = value;
    }

    /**
     * Gets the value of the dbtacc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDBTACC() {
        return dbtacc;
    }

    /**
     * Sets the value of the dbtacc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDBTACC(String value) {
        this.dbtacc = value;
    }

    /**
     * Gets the value of the dbtbrn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDBTBRN() {
        return dbtbrn;
    }

    /**
     * Sets the value of the dbtbrn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDBTBRN(String value) {
        this.dbtbrn = value;
    }

    /**
     * Gets the value of the drsetlccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRSETLCCY() {
        return drsetlccy;
    }

    /**
     * Sets the value of the drsetlccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRSETLCCY(String value) {
        this.drsetlccy = value;
    }

    /**
     * Gets the value of the loanstmtcycle property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANSTMTCYCLE() {
        return loanstmtcycle;
    }

    /**
     * Sets the value of the loanstmtcycle property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANSTMTCYCLE(String value) {
        this.loanstmtcycle = value;
    }

    /**
     * Gets the value of the loanstmttype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANSTMTTYPE() {
        return loanstmttype;
    }

    /**
     * Sets the value of the loanstmttype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANSTMTTYPE(String value) {
        this.loanstmttype = value;
    }

    /**
     * Gets the value of the statementday property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSTATEMENTDAY() {
        return statementday;
    }

    /**
     * Sets the value of the statementday property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSTATEMENTDAY(BigDecimal value) {
        this.statementday = value;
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
     * Gets the value of the bothdays property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBOTHDAYS() {
        return bothdays;
    }

    /**
     * Sets the value of the bothdays property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBOTHDAYS(String value) {
        this.bothdays = value;
    }

    /**
     * Gets the value of the parentconref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARENTCONREF() {
        return parentconref;
    }

    /**
     * Sets the value of the parentconref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARENTCONREF(String value) {
        this.parentconref = value;
    }

    /**
     * Gets the value of the assignedcontract property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getASSIGNEDCONTRACT() {
        return assignedcontract;
    }

    /**
     * Sets the value of the assignedcontract property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setASSIGNEDCONTRACT(String value) {
        this.assignedcontract = value;
    }

    /**
     * Gets the value of the syndicationrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSYNDICATIONREFNO() {
        return syndicationrefno;
    }

    /**
     * Sets the value of the syndicationrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSYNDICATIONREFNO(String value) {
        this.syndicationrefno = value;
    }

    /**
     * Gets the value of the borrowerleg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBORROWERLEG() {
        return borrowerleg;
    }

    /**
     * Sets the value of the borrowerleg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBORROWERLEG(String value) {
        this.borrowerleg = value;
    }

    /**
     * Gets the value of the drawdownno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDRAWDOWNNO() {
        return drawdownno;
    }

    /**
     * Sets the value of the drawdownno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDRAWDOWNNO(BigDecimal value) {
        this.drawdownno = value;
    }

    /**
     * Gets the value of the introlledamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINTROLLEDAMT() {
        return introlledamt;
    }

    /**
     * Sets the value of the introlledamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINTROLLEDAMT(BigDecimal value) {
        this.introlledamt = value;
    }

    /**
     * Gets the value of the trancherefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANCHEREFNO() {
        return trancherefno;
    }

    /**
     * Sets the value of the trancherefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANCHEREFNO(String value) {
        this.trancherefno = value;
    }

    /**
     * Gets the value of the maxdrawdownamount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXDRAWDOWNAMOUNT() {
        return maxdrawdownamount;
    }

    /**
     * Sets the value of the maxdrawdownamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXDRAWDOWNAMOUNT(BigDecimal value) {
        this.maxdrawdownamount = value;
    }

    /**
     * Gets the value of the apy property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAPY() {
        return apy;
    }

    /**
     * Sets the value of the apy property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAPY(BigDecimal value) {
        this.apy = value;
    }

    /**
     * Gets the value of the multiplecif property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMULTIPLECIF() {
        return multiplecif;
    }

    /**
     * Sets the value of the multiplecif property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMULTIPLECIF(String value) {
        this.multiplecif = value;
    }

    /**
     * Gets the value of the riskfreeexpamount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRISKFREEEXPAMOUNT() {
        return riskfreeexpamount;
    }

    /**
     * Sets the value of the riskfreeexpamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRISKFREEEXPAMOUNT(BigDecimal value) {
        this.riskfreeexpamount = value;
    }

    /**
     * Gets the value of the exposurecategory property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPOSURECATEGORY() {
        return exposurecategory;
    }

    /**
     * Sets the value of the exposurecategory property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPOSURECATEGORY(String value) {
        this.exposurecategory = value;
    }

    /**
     * Gets the value of the autoprovreqd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOPROVREQD() {
        return autoprovreqd;
    }

    /**
     * Sets the value of the autoprovreqd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOPROVREQD(String value) {
        this.autoprovreqd = value;
    }

    /**
     * Gets the value of the annuityloan property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getANNUITYLOAN() {
        return annuityloan;
    }

    /**
     * Sets the value of the annuityloan property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setANNUITYLOAN(String value) {
        this.annuityloan = value;
    }

    /**
     * Gets the value of the intperiodbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTPERIODBASIS() {
        return intperiodbasis;
    }

    /**
     * Sets the value of the intperiodbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTPERIODBASIS(String value) {
        this.intperiodbasis = value;
    }

    /**
     * Gets the value of the allowprepay property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALLOWPREPAY() {
        return allowprepay;
    }

    /**
     * Sets the value of the allowprepay property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALLOWPREPAY(String value) {
        this.allowprepay = value;
    }

    /**
     * Gets the value of the contractderivedstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTDERIVEDSTATUS() {
        return contractderivedstatus;
    }

    /**
     * Sets the value of the contractderivedstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTDERIVEDSTATUS(String value) {
        this.contractderivedstatus = value;
    }

    /**
     * Gets the value of the provccytype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROVCCYTYPE() {
        return provccytype;
    }

    /**
     * Sets the value of the provccytype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROVCCYTYPE(String value) {
        this.provccytype = value;
    }

    /**
     * Gets the value of the userinputmatdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getUSERINPUTMATDATE() {
        return userinputmatdate;
    }

    /**
     * Sets the value of the userinputmatdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setUSERINPUTMATDATE(XMLGregorianCalendar value) {
        this.userinputmatdate = value;
    }

    /**
     * Gets the value of the internalswaprefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERNALSWAPREFNO() {
        return internalswaprefno;
    }

    /**
     * Sets the value of the internalswaprefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERNALSWAPREFNO(String value) {
        this.internalswaprefno = value;
    }

    /**
     * Gets the value of the billingnoticedays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBILLINGNOTICEDAYS() {
        return billingnoticedays;
    }

    /**
     * Sets the value of the billingnoticedays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBILLINGNOTICEDAYS(BigDecimal value) {
        this.billingnoticedays = value;
    }

    /**
     * Gets the value of the lastavailabledate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLASTAVAILABLEDATE() {
        return lastavailabledate;
    }

    /**
     * Sets the value of the lastavailabledate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLASTAVAILABLEDATE(XMLGregorianCalendar value) {
        this.lastavailabledate = value;
    }

    /**
     * Gets the value of the adminid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADMINID() {
        return adminid;
    }

    /**
     * Sets the value of the adminid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADMINID(String value) {
        this.adminid = value;
    }

    /**
     * Gets the value of the cascadeparticipation property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCASCADEPARTICIPATION() {
        return cascadeparticipation;
    }

    /**
     * Sets the value of the cascadeparticipation property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCASCADEPARTICIPATION(String value) {
        this.cascadeparticipation = value;
    }

    /**
     * Gets the value of the settlementseqno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSETTLEMENTSEQNO() {
        return settlementseqno;
    }

    /**
     * Sets the value of the settlementseqno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSETTLEMENTSEQNO(BigDecimal value) {
        this.settlementseqno = value;
    }

    /**
     * Gets the value of the parentcontractrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARENTCONTRACTREFNO() {
        return parentcontractrefno;
    }

    /**
     * Sets the value of the parentcontractrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARENTCONTRACTREFNO(String value) {
        this.parentcontractrefno = value;
    }

    /**
     * Gets the value of the rolloverindicator property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOVERINDICATOR() {
        return rolloverindicator;
    }

    /**
     * Sets the value of the rolloverindicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOVERINDICATOR(String value) {
        this.rolloverindicator = value;
    }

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
     * Gets the value of the latvernocc property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATVERNOCC() {
        return latvernocc;
    }

    /**
     * Sets the value of the latvernocc property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATVERNOCC(BigDecimal value) {
        this.latvernocc = value;
    }

    /**
     * Gets the value of the authstatcc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTATCC() {
        return authstatcc;
    }

    /**
     * Sets the value of the authstatcc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTATCC(String value) {
        this.authstatcc = value;
    }

    /**
     * Gets the value of the contccycc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTCCYCC() {
        return contccycc;
    }

    /**
     * Sets the value of the contccycc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTCCYCC(String value) {
        this.contccycc = value;
    }

    /**
     * Gets the value of the exrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXREFNO() {
        return exrefno;
    }

    /**
     * Sets the value of the exrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXREFNO(String value) {
        this.exrefno = value;
    }

    /**
     * Gets the value of the stopdtcc property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSTOPDTCC() {
        return stopdtcc;
    }

    /**
     * Sets the value of the stopdtcc property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSTOPDTCC(XMLGregorianCalendar value) {
        this.stopdtcc = value;
    }

    /**
     * Gets the value of the fldsource property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFLDSOURCE() {
        return fldsource;
    }

    /**
     * Sets the value of the fldsource property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFLDSOURCE(String value) {
        this.fldsource = value;
    }

    /**
     * Gets the value of the prdcdcc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCDCC() {
        return prdcdcc;
    }

    /**
     * Sets the value of the prdcdcc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCDCC(String value) {
        this.prdcdcc = value;
    }

    /**
     * Gets the value of the prdtpcc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDTPCC() {
        return prdtpcc;
    }

    /**
     * Sets the value of the prdtpcc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDTPCC(String value) {
        this.prdtpcc = value;
    }

    /**
     * Gets the value of the prdcdcp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCDCP() {
        return prdcdcp;
    }

    /**
     * Sets the value of the prdcdcp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCDCP(String value) {
        this.prdcdcp = value;
    }

    /**
     * Gets the value of the productdescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTDESCRIPTION() {
        return productdescription;
    }

    /**
     * Sets the value of the productdescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTDESCRIPTION(String value) {
        this.productdescription = value;
    }

    /**
     * Gets the value of the moducp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODUCP() {
        return moducp;
    }

    /**
     * Sets the value of the moducp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODUCP(String value) {
        this.moducp = value;
    }

    /**
     * Gets the value of the prdtypcp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDTYPCP() {
        return prdtypcp;
    }

    /**
     * Sets the value of the prdtypcp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDTYPCP(String value) {
        this.prdtypcp = value;
    }

    /**
     * Gets the value of the prdlpm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDLPM() {
        return prdlpm;
    }

    /**
     * Sets the value of the prdlpm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDLPM(String value) {
        this.prdlpm = value;
    }

    /**
     * Gets the value of the pmntmthdlpm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPMNTMTHDLPM() {
        return pmntmthdlpm;
    }

    /**
     * Sets the value of the pmntmthdlpm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPMNTMTHDLPM(String value) {
        this.pmntmthdlpm = value;
    }

    /**
     * Gets the value of the prdtyplpm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDTYPLPM() {
        return prdtyplpm;
    }

    /**
     * Sets the value of the prdtyplpm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDTYPLPM(String value) {
        this.prdtyplpm = value;
    }

    /**
     * Gets the value of the contractrefnocb property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTREFNOCB() {
        return contractrefnocb;
    }

    /**
     * Sets the value of the contractrefnocb property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTREFNOCB(String value) {
        this.contractrefnocb = value;
    }

    /**
     * Gets the value of the outstamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOUTSTAMT() {
        return outstamt;
    }

    /**
     * Sets the value of the outstamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOUTSTAMT(BigDecimal value) {
        this.outstamt = value;
    }

    /**
     * Gets the value of the contrefui property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTREFUI() {
        return contrefui;
    }

    /**
     * Sets the value of the contrefui property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTREFUI(String value) {
        this.contrefui = value;
    }

    /**
     * Gets the value of the vernoui property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVERNOUI() {
        return vernoui;
    }

    /**
     * Sets the value of the vernoui property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVERNOUI(BigDecimal value) {
        this.vernoui = value;
    }

    /**
     * Gets the value of the custname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTNAME() {
        return custname;
    }

    /**
     * Sets the value of the custname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTNAME(String value) {
        this.custname = value;
    }

    /**
     * Gets the value of the craccdesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRACCDESC() {
        return craccdesc;
    }

    /**
     * Sets the value of the craccdesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRACCDESC(String value) {
        this.craccdesc = value;
    }

    /**
     * Gets the value of the draccdesc1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRACCDESC1() {
        return draccdesc1;
    }

    /**
     * Sets the value of the draccdesc1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRACCDESC1(String value) {
        this.draccdesc1 = value;
    }

    /**
     * Gets the value of the prdschtyp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDSCHTYP() {
        return prdschtyp;
    }

    /**
     * Sets the value of the prdschtyp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDSCHTYP(String value) {
        this.prdschtyp = value;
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
     * Gets the value of the conrefnolog property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNOLOG() {
        return conrefnolog;
    }

    /**
     * Sets the value of the conrefnolog property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNOLOG(String value) {
        this.conrefnolog = value;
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
     * Gets the value of the deposituismst property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDEPOSITUISMST() {
        return deposituismst;
    }

    /**
     * Sets the value of the deposituismst property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDEPOSITUISMST(String value) {
        this.deposituismst = value;
    }

    /**
     * Gets the value of the commitmentuismst property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMITMENTUISMST() {
        return commitmentuismst;
    }

    /**
     * Sets the value of the commitmentuismst property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMITMENTUISMST(String value) {
        this.commitmentuismst = value;
    }

    /**
     * Gets the value of the accountuismst property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTUISMST() {
        return accountuismst;
    }

    /**
     * Sets the value of the accountuismst property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTUISMST(String value) {
        this.accountuismst = value;
    }

    /**
     * Gets the value of the uncoverdamtuismst property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getUNCOVERDAMTUISMST() {
        return uncoverdamtuismst;
    }

    /**
     * Sets the value of the uncoverdamtuismst property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setUNCOVERDAMTUISMST(BigDecimal value) {
        this.uncoverdamtuismst = value;
    }

    /**
     * Gets the value of the ldtbsContractSchedules property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ldtbsContractSchedules property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLdtbsContractSchedules().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractFullType.LdtbsContractSchedules }
     * 
     * 
     * @return
     *     The value of the ldtbsContractSchedules property.
     */
    public List<ContractFullType.LdtbsContractSchedules> getLdtbsContractSchedules() {
        if (ldtbsContractSchedules == null) {
            ldtbsContractSchedules = new ArrayList<>();
        }
        return this.ldtbsContractSchedules;
    }

    /**
     * Gets the value of the ldtbsContractRollIntRates property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ldtbsContractRollIntRates property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLdtbsContractRollIntRates().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractFullType.LdtbsContractRollIntRates }
     * 
     * 
     * @return
     *     The value of the ldtbsContractRollIntRates property.
     */
    public List<ContractFullType.LdtbsContractRollIntRates> getLdtbsContractRollIntRates() {
        if (ldtbsContractRollIntRates == null) {
            ldtbsContractRollIntRates = new ArrayList<>();
        }
        return this.ldtbsContractRollIntRates;
    }

    /**
     * Gets the value of the ldtbsContractPreference property.
     * 
     * @return
     *     possible object is
     *     {@link ContractFullType.LdtbsContractPreference }
     *     
     */
    public ContractFullType.LdtbsContractPreference getLdtbsContractPreference() {
        return ldtbsContractPreference;
    }

    /**
     * Sets the value of the ldtbsContractPreference property.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractFullType.LdtbsContractPreference }
     *     
     */
    public void setLdtbsContractPreference(ContractFullType.LdtbsContractPreference value) {
        this.ldtbsContractPreference = value;
    }

    /**
     * Gets the value of the ldtbsContractRollover property.
     * 
     * @return
     *     possible object is
     *     {@link ContractFullType.LdtbsContractRollover }
     *     
     */
    public ContractFullType.LdtbsContractRollover getLdtbsContractRollover() {
        return ldtbsContractRollover;
    }

    /**
     * Sets the value of the ldtbsContractRollover property.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractFullType.LdtbsContractRollover }
     *     
     */
    public void setLdtbsContractRollover(ContractFullType.LdtbsContractRollover value) {
        this.ldtbsContractRollover = value;
    }

    /**
     * Gets the value of the scheduleSummary property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the scheduleSummary property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getScheduleSummary().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractFullType.ScheduleSummary }
     * 
     * 
     * @return
     *     The value of the scheduleSummary property.
     */
    public List<ContractFullType.ScheduleSummary> getScheduleSummary() {
        if (scheduleSummary == null) {
            scheduleSummary = new ArrayList<>();
        }
        return this.scheduleSummary;
    }

    /**
     * Gets the value of the scheduleDates property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the scheduleDates property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getScheduleDates().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractFullType.ScheduleDates }
     * 
     * 
     * @return
     *     The value of the scheduleDates property.
     */
    public List<ContractFullType.ScheduleDates> getScheduleDates() {
        if (scheduleDates == null) {
            scheduleDates = new ArrayList<>();
        }
        return this.scheduleDates;
    }

    /**
     * Gets the value of the scheduleHistSummary property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the scheduleHistSummary property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getScheduleHistSummary().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractFullType.ScheduleHistSummary }
     * 
     * 
     * @return
     *     The value of the scheduleHistSummary property.
     */
    public List<ContractFullType.ScheduleHistSummary> getScheduleHistSummary() {
        if (scheduleHistSummary == null) {
            scheduleHistSummary = new ArrayList<>();
        }
        return this.scheduleHistSummary;
    }

    /**
     * Gets the value of the mstbsDlyMsgOut property.
     * 
     * @return
     *     possible object is
     *     {@link ContractFullType.MstbsDlyMsgOut }
     *     
     */
    public ContractFullType.MstbsDlyMsgOut getMstbsDlyMsgOut() {
        return mstbsDlyMsgOut;
    }

    /**
     * Sets the value of the mstbsDlyMsgOut property.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractFullType.MstbsDlyMsgOut }
     *     
     */
    public void setMstbsDlyMsgOut(ContractFullType.MstbsDlyMsgOut value) {
        this.mstbsDlyMsgOut = value;
    }

    /**
     * Gets the value of the effectiveIntRate property.
     * 
     * @return
     *     possible object is
     *     {@link DactrtrtFullType }
     *     
     */
    public DactrtrtFullType getEffectiveIntRate() {
        return effectiveIntRate;
    }

    /**
     * Sets the value of the effectiveIntRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link DactrtrtFullType }
     *     
     */
    public void setEffectiveIntRate(DactrtrtFullType value) {
        this.effectiveIntRate = value;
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
     * Gets the value of the intrest property.
     * 
     * @return
     *     possible object is
     *     {@link CfctrihgFullType }
     *     
     */
    public CfctrihgFullType getIntrest() {
        return intrest;
    }

    /**
     * Sets the value of the intrest property.
     * 
     * @param value
     *     allowed object is
     *     {@link CfctrihgFullType }
     *     
     */
    public void setIntrest(CfctrihgFullType value) {
        this.intrest = value;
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
     *         <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERSIONNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="HOLIDAYCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IGNOREHOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMORTISATIONTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQBACKVALUEDSCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQUIDATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVOLVINGCOMMITMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DEDUCTTAXONCAPITALISATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVEACROSSMONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CASCADESCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STATUSCONTROL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERIFYFUNDSFORPRINCIPAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOTCREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAYMONTHSFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACTSCHEDULETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERIFYFUNDSFORINTEREST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERIFYFUNDSFORPENALTYAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRACKRECEIVABLEMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRACKRECEIVABLEALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCHEDULEMOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTIALPAYMENTMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="USERDEFINEDSCHED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRSAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SGEN_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DEMANDBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVEPAYMENTSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVEREVISIONSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVECOMMREDNSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVEDISBURSESCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUNDINGREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCYROUNDRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCYDECIMALS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CCYROUNDUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RVNCONSIDERBRANCHHOLIDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MCONSIDERBRANCHHOLIDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONSIDERBRANCHHOLIDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APLYFACLTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLYCONTRACTHOLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLYLOCALHOLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHKRATECODECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSCHCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSCHAPPLYFACILITYHOLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSCHAPPLYCONTRACTHOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSCHAPPLYLOCALHOLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAXINTPAYPERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXRATEREVPERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXT_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "contractrefno",
        "versionno",
        "eventseqno",
        "holidayccy",
        "ignoreholidays",
        "amortisationtype",
        "liqbackvaluedschedules",
        "liquidation",
        "revolvingcommitment",
        "deducttaxoncapitalisation",
        "moveacrossmonth",
        "cascadeschedules",
        "statuscontrol",
        "verifyfundsforprincipal",
        "notcreqd",
        "holidaymonthsflag",
        "contractscheduletype",
        "verifyfundsforinterest",
        "verifyfundsforpenaltyamt",
        "trackreceivablemliq",
        "trackreceivablealiq",
        "verifyfunds",
        "schedulemovement",
        "partialpaymentmliq",
        "userdefinedsched",
        "trsapplicable",
        "sgenreqd",
        "demandbasis",
        "movepaymentsch",
        "moverevisionsch",
        "movecommrednsch",
        "movedisbursesch",
        "roundingreqd",
        "ccyroundrule",
        "ccydecimals",
        "ccyroundunit",
        "rvnconsiderbranchholiday",
        "mconsiderbranchholiday",
        "considerbranchholiday",
        "aplyfacltccy",
        "applycontractholccy",
        "applylocalholccy",
        "chkratecodeccy",
        "mschccy",
        "mschapplyfacilityholccy",
        "mschapplycontractholccy",
        "mschapplylocalholccy",
        "maxintpayperiod",
        "maxraterevperiod",
        "extcharge"
    })
    public static class LdtbsContractPreference {

        @XmlElement(name = "CONTRACTREFNO")
        protected String contractrefno;
        @XmlElement(name = "VERSIONNO")
        protected BigDecimal versionno;
        @XmlElement(name = "EVENTSEQNO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "HOLIDAYCCY")
        protected String holidayccy;
        @XmlElement(name = "IGNOREHOLIDAYS")
        protected String ignoreholidays;
        @XmlElement(name = "AMORTISATIONTYPE")
        protected String amortisationtype;
        @XmlElement(name = "LIQBACKVALUEDSCHEDULES")
        protected String liqbackvaluedschedules;
        @XmlElement(name = "LIQUIDATION")
        protected String liquidation;
        @XmlElement(name = "REVOLVINGCOMMITMENT")
        protected String revolvingcommitment;
        @XmlElement(name = "DEDUCTTAXONCAPITALISATION")
        protected String deducttaxoncapitalisation;
        @XmlElement(name = "MOVEACROSSMONTH")
        protected String moveacrossmonth;
        @XmlElement(name = "CASCADESCHEDULES")
        protected String cascadeschedules;
        @XmlElement(name = "STATUSCONTROL")
        protected String statuscontrol;
        @XmlElement(name = "VERIFYFUNDSFORPRINCIPAL")
        protected String verifyfundsforprincipal;
        @XmlElement(name = "NOTCREQD")
        protected String notcreqd;
        @XmlElement(name = "HOLIDAYMONTHSFLAG")
        protected String holidaymonthsflag;
        @XmlElement(name = "CONTRACTSCHEDULETYPE")
        protected String contractscheduletype;
        @XmlElement(name = "VERIFYFUNDSFORINTEREST")
        protected String verifyfundsforinterest;
        @XmlElement(name = "VERIFYFUNDSFORPENALTYAMT")
        protected String verifyfundsforpenaltyamt;
        @XmlElement(name = "TRACKRECEIVABLEMLIQ")
        protected String trackreceivablemliq;
        @XmlElement(name = "TRACKRECEIVABLEALIQ")
        protected String trackreceivablealiq;
        @XmlElement(name = "VERIFYFUNDS")
        protected String verifyfunds;
        @XmlElement(name = "SCHEDULEMOVEMENT")
        protected String schedulemovement;
        @XmlElement(name = "PARTIALPAYMENTMLIQ")
        protected String partialpaymentmliq;
        @XmlElement(name = "USERDEFINEDSCHED")
        protected String userdefinedsched;
        @XmlElement(name = "TRSAPPLICABLE")
        protected String trsapplicable;
        @XmlElement(name = "SGEN_REQD")
        protected String sgenreqd;
        @XmlElement(name = "DEMANDBASIS")
        protected String demandbasis;
        @XmlElement(name = "MOVEPAYMENTSCH")
        protected String movepaymentsch;
        @XmlElement(name = "MOVEREVISIONSCH")
        protected String moverevisionsch;
        @XmlElement(name = "MOVECOMMREDNSCH")
        protected String movecommrednsch;
        @XmlElement(name = "MOVEDISBURSESCH")
        protected String movedisbursesch;
        @XmlElement(name = "ROUNDINGREQD")
        protected String roundingreqd;
        @XmlElement(name = "CCYROUNDRULE")
        protected String ccyroundrule;
        @XmlElement(name = "CCYDECIMALS")
        protected BigDecimal ccydecimals;
        @XmlElement(name = "CCYROUNDUNIT")
        protected BigDecimal ccyroundunit;
        @XmlElement(name = "RVNCONSIDERBRANCHHOLIDAY")
        protected String rvnconsiderbranchholiday;
        @XmlElement(name = "MCONSIDERBRANCHHOLIDAY")
        protected String mconsiderbranchholiday;
        @XmlElement(name = "CONSIDERBRANCHHOLIDAY")
        protected String considerbranchholiday;
        @XmlElement(name = "APLYFACLTCCY")
        protected String aplyfacltccy;
        @XmlElement(name = "APPLYCONTRACTHOLCCY")
        protected String applycontractholccy;
        @XmlElement(name = "APPLYLOCALHOLCCY")
        protected String applylocalholccy;
        @XmlElement(name = "CHKRATECODECCY")
        protected String chkratecodeccy;
        @XmlElement(name = "MSCHCCY")
        protected String mschccy;
        @XmlElement(name = "MSCHAPPLYFACILITYHOLCCY")
        protected String mschapplyfacilityholccy;
        @XmlElement(name = "MSCHAPPLYCONTRACTHOL_CCY")
        protected String mschapplycontractholccy;
        @XmlElement(name = "MSCHAPPLYLOCALHOLCCY")
        protected String mschapplylocalholccy;
        @XmlElement(name = "MAXINTPAYPERIOD")
        protected BigDecimal maxintpayperiod;
        @XmlElement(name = "MAXRATEREVPERIOD")
        protected BigDecimal maxraterevperiod;
        @XmlElement(name = "EXT_CHARGE")
        protected String extcharge;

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
         * Gets the value of the versionno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVERSIONNO() {
            return versionno;
        }

        /**
         * Sets the value of the versionno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVERSIONNO(BigDecimal value) {
            this.versionno = value;
        }

        /**
         * Gets the value of the eventseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Sets the value of the eventseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
        }

        /**
         * Gets the value of the holidayccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCCY() {
            return holidayccy;
        }

        /**
         * Sets the value of the holidayccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCCY(String value) {
            this.holidayccy = value;
        }

        /**
         * Gets the value of the ignoreholidays property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIGNOREHOLIDAYS() {
            return ignoreholidays;
        }

        /**
         * Sets the value of the ignoreholidays property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIGNOREHOLIDAYS(String value) {
            this.ignoreholidays = value;
        }

        /**
         * Gets the value of the amortisationtype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMORTISATIONTYPE() {
            return amortisationtype;
        }

        /**
         * Sets the value of the amortisationtype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMORTISATIONTYPE(String value) {
            this.amortisationtype = value;
        }

        /**
         * Gets the value of the liqbackvaluedschedules property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQBACKVALUEDSCHEDULES() {
            return liqbackvaluedschedules;
        }

        /**
         * Sets the value of the liqbackvaluedschedules property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQBACKVALUEDSCHEDULES(String value) {
            this.liqbackvaluedschedules = value;
        }

        /**
         * Gets the value of the liquidation property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQUIDATION() {
            return liquidation;
        }

        /**
         * Sets the value of the liquidation property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQUIDATION(String value) {
            this.liquidation = value;
        }

        /**
         * Gets the value of the revolvingcommitment property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVOLVINGCOMMITMENT() {
            return revolvingcommitment;
        }

        /**
         * Sets the value of the revolvingcommitment property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVOLVINGCOMMITMENT(String value) {
            this.revolvingcommitment = value;
        }

        /**
         * Gets the value of the deducttaxoncapitalisation property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEDUCTTAXONCAPITALISATION() {
            return deducttaxoncapitalisation;
        }

        /**
         * Sets the value of the deducttaxoncapitalisation property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEDUCTTAXONCAPITALISATION(String value) {
            this.deducttaxoncapitalisation = value;
        }

        /**
         * Gets the value of the moveacrossmonth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEACROSSMONTH() {
            return moveacrossmonth;
        }

        /**
         * Sets the value of the moveacrossmonth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEACROSSMONTH(String value) {
            this.moveacrossmonth = value;
        }

        /**
         * Gets the value of the cascadeschedules property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCASCADESCHEDULES() {
            return cascadeschedules;
        }

        /**
         * Sets the value of the cascadeschedules property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCASCADESCHEDULES(String value) {
            this.cascadeschedules = value;
        }

        /**
         * Gets the value of the statuscontrol property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATUSCONTROL() {
            return statuscontrol;
        }

        /**
         * Sets the value of the statuscontrol property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATUSCONTROL(String value) {
            this.statuscontrol = value;
        }

        /**
         * Gets the value of the verifyfundsforprincipal property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERIFYFUNDSFORPRINCIPAL() {
            return verifyfundsforprincipal;
        }

        /**
         * Sets the value of the verifyfundsforprincipal property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERIFYFUNDSFORPRINCIPAL(String value) {
            this.verifyfundsforprincipal = value;
        }

        /**
         * Gets the value of the notcreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOTCREQD() {
            return notcreqd;
        }

        /**
         * Sets the value of the notcreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOTCREQD(String value) {
            this.notcreqd = value;
        }

        /**
         * Gets the value of the holidaymonthsflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYMONTHSFLAG() {
            return holidaymonthsflag;
        }

        /**
         * Sets the value of the holidaymonthsflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYMONTHSFLAG(String value) {
            this.holidaymonthsflag = value;
        }

        /**
         * Gets the value of the contractscheduletype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTSCHEDULETYPE() {
            return contractscheduletype;
        }

        /**
         * Sets the value of the contractscheduletype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTSCHEDULETYPE(String value) {
            this.contractscheduletype = value;
        }

        /**
         * Gets the value of the verifyfundsforinterest property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERIFYFUNDSFORINTEREST() {
            return verifyfundsforinterest;
        }

        /**
         * Sets the value of the verifyfundsforinterest property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERIFYFUNDSFORINTEREST(String value) {
            this.verifyfundsforinterest = value;
        }

        /**
         * Gets the value of the verifyfundsforpenaltyamt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERIFYFUNDSFORPENALTYAMT() {
            return verifyfundsforpenaltyamt;
        }

        /**
         * Sets the value of the verifyfundsforpenaltyamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERIFYFUNDSFORPENALTYAMT(String value) {
            this.verifyfundsforpenaltyamt = value;
        }

        /**
         * Gets the value of the trackreceivablemliq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACKRECEIVABLEMLIQ() {
            return trackreceivablemliq;
        }

        /**
         * Sets the value of the trackreceivablemliq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACKRECEIVABLEMLIQ(String value) {
            this.trackreceivablemliq = value;
        }

        /**
         * Gets the value of the trackreceivablealiq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACKRECEIVABLEALIQ() {
            return trackreceivablealiq;
        }

        /**
         * Sets the value of the trackreceivablealiq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACKRECEIVABLEALIQ(String value) {
            this.trackreceivablealiq = value;
        }

        /**
         * Gets the value of the verifyfunds property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERIFYFUNDS() {
            return verifyfunds;
        }

        /**
         * Sets the value of the verifyfunds property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERIFYFUNDS(String value) {
            this.verifyfunds = value;
        }

        /**
         * Gets the value of the schedulemovement property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEMOVEMENT() {
            return schedulemovement;
        }

        /**
         * Sets the value of the schedulemovement property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEMOVEMENT(String value) {
            this.schedulemovement = value;
        }

        /**
         * Gets the value of the partialpaymentmliq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTIALPAYMENTMLIQ() {
            return partialpaymentmliq;
        }

        /**
         * Sets the value of the partialpaymentmliq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTIALPAYMENTMLIQ(String value) {
            this.partialpaymentmliq = value;
        }

        /**
         * Gets the value of the userdefinedsched property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSERDEFINEDSCHED() {
            return userdefinedsched;
        }

        /**
         * Sets the value of the userdefinedsched property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSERDEFINEDSCHED(String value) {
            this.userdefinedsched = value;
        }

        /**
         * Gets the value of the trsapplicable property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRSAPPLICABLE() {
            return trsapplicable;
        }

        /**
         * Sets the value of the trsapplicable property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRSAPPLICABLE(String value) {
            this.trsapplicable = value;
        }

        /**
         * Gets the value of the sgenreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSGENREQD() {
            return sgenreqd;
        }

        /**
         * Sets the value of the sgenreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSGENREQD(String value) {
            this.sgenreqd = value;
        }

        /**
         * Gets the value of the demandbasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEMANDBASIS() {
            return demandbasis;
        }

        /**
         * Sets the value of the demandbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEMANDBASIS(String value) {
            this.demandbasis = value;
        }

        /**
         * Gets the value of the movepaymentsch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEPAYMENTSCH() {
            return movepaymentsch;
        }

        /**
         * Sets the value of the movepaymentsch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEPAYMENTSCH(String value) {
            this.movepaymentsch = value;
        }

        /**
         * Gets the value of the moverevisionsch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEREVISIONSCH() {
            return moverevisionsch;
        }

        /**
         * Sets the value of the moverevisionsch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEREVISIONSCH(String value) {
            this.moverevisionsch = value;
        }

        /**
         * Gets the value of the movecommrednsch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVECOMMREDNSCH() {
            return movecommrednsch;
        }

        /**
         * Sets the value of the movecommrednsch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVECOMMREDNSCH(String value) {
            this.movecommrednsch = value;
        }

        /**
         * Gets the value of the movedisbursesch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEDISBURSESCH() {
            return movedisbursesch;
        }

        /**
         * Sets the value of the movedisbursesch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEDISBURSESCH(String value) {
            this.movedisbursesch = value;
        }

        /**
         * Gets the value of the roundingreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUNDINGREQD() {
            return roundingreqd;
        }

        /**
         * Sets the value of the roundingreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUNDINGREQD(String value) {
            this.roundingreqd = value;
        }

        /**
         * Gets the value of the ccyroundrule property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYROUNDRULE() {
            return ccyroundrule;
        }

        /**
         * Sets the value of the ccyroundrule property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYROUNDRULE(String value) {
            this.ccyroundrule = value;
        }

        /**
         * Gets the value of the ccydecimals property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCCYDECIMALS() {
            return ccydecimals;
        }

        /**
         * Sets the value of the ccydecimals property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCCYDECIMALS(BigDecimal value) {
            this.ccydecimals = value;
        }

        /**
         * Gets the value of the ccyroundunit property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCCYROUNDUNIT() {
            return ccyroundunit;
        }

        /**
         * Sets the value of the ccyroundunit property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCCYROUNDUNIT(BigDecimal value) {
            this.ccyroundunit = value;
        }

        /**
         * Gets the value of the rvnconsiderbranchholiday property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRVNCONSIDERBRANCHHOLIDAY() {
            return rvnconsiderbranchholiday;
        }

        /**
         * Sets the value of the rvnconsiderbranchholiday property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRVNCONSIDERBRANCHHOLIDAY(String value) {
            this.rvnconsiderbranchholiday = value;
        }

        /**
         * Gets the value of the mconsiderbranchholiday property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMCONSIDERBRANCHHOLIDAY() {
            return mconsiderbranchholiday;
        }

        /**
         * Sets the value of the mconsiderbranchholiday property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMCONSIDERBRANCHHOLIDAY(String value) {
            this.mconsiderbranchholiday = value;
        }

        /**
         * Gets the value of the considerbranchholiday property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONSIDERBRANCHHOLIDAY() {
            return considerbranchholiday;
        }

        /**
         * Sets the value of the considerbranchholiday property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONSIDERBRANCHHOLIDAY(String value) {
            this.considerbranchholiday = value;
        }

        /**
         * Gets the value of the aplyfacltccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPLYFACLTCCY() {
            return aplyfacltccy;
        }

        /**
         * Sets the value of the aplyfacltccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPLYFACLTCCY(String value) {
            this.aplyfacltccy = value;
        }

        /**
         * Gets the value of the applycontractholccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYCONTRACTHOLCCY() {
            return applycontractholccy;
        }

        /**
         * Sets the value of the applycontractholccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYCONTRACTHOLCCY(String value) {
            this.applycontractholccy = value;
        }

        /**
         * Gets the value of the applylocalholccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYLOCALHOLCCY() {
            return applylocalholccy;
        }

        /**
         * Sets the value of the applylocalholccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYLOCALHOLCCY(String value) {
            this.applylocalholccy = value;
        }

        /**
         * Gets the value of the chkratecodeccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHKRATECODECCY() {
            return chkratecodeccy;
        }

        /**
         * Sets the value of the chkratecodeccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHKRATECODECCY(String value) {
            this.chkratecodeccy = value;
        }

        /**
         * Gets the value of the mschccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSCHCCY() {
            return mschccy;
        }

        /**
         * Sets the value of the mschccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSCHCCY(String value) {
            this.mschccy = value;
        }

        /**
         * Gets the value of the mschapplyfacilityholccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSCHAPPLYFACILITYHOLCCY() {
            return mschapplyfacilityholccy;
        }

        /**
         * Sets the value of the mschapplyfacilityholccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSCHAPPLYFACILITYHOLCCY(String value) {
            this.mschapplyfacilityholccy = value;
        }

        /**
         * Gets the value of the mschapplycontractholccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSCHAPPLYCONTRACTHOLCCY() {
            return mschapplycontractholccy;
        }

        /**
         * Sets the value of the mschapplycontractholccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSCHAPPLYCONTRACTHOLCCY(String value) {
            this.mschapplycontractholccy = value;
        }

        /**
         * Gets the value of the mschapplylocalholccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSCHAPPLYLOCALHOLCCY() {
            return mschapplylocalholccy;
        }

        /**
         * Sets the value of the mschapplylocalholccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSCHAPPLYLOCALHOLCCY(String value) {
            this.mschapplylocalholccy = value;
        }

        /**
         * Gets the value of the maxintpayperiod property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXINTPAYPERIOD() {
            return maxintpayperiod;
        }

        /**
         * Sets the value of the maxintpayperiod property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXINTPAYPERIOD(BigDecimal value) {
            this.maxintpayperiod = value;
        }

        /**
         * Gets the value of the maxraterevperiod property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXRATEREVPERIOD() {
            return maxraterevperiod;
        }

        /**
         * Sets the value of the maxraterevperiod property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXRATEREVPERIOD(BigDecimal value) {
            this.maxraterevperiod = value;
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
     *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SPLITNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "eventseqno",
        "rate",
        "basis",
        "spread",
        "ratetype",
        "codeusage",
        "ratecode",
        "margin",
        "splitno",
        "amount",
        "intbasis",
        "tenor"
    })
    public static class LdtbsContractRollIntRates {

        @XmlElement(name = "COMPONENT")
        protected String component;
        @XmlElement(name = "EVENTSEQNO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "RATE")
        protected BigDecimal rate;
        @XmlElement(name = "BASIS")
        protected String basis;
        @XmlElement(name = "SPREAD")
        protected BigDecimal spread;
        @XmlElement(name = "RATETYPE")
        protected String ratetype;
        @XmlElement(name = "CODEUSAGE")
        protected String codeusage;
        @XmlElement(name = "RATECODE")
        protected String ratecode;
        @XmlElement(name = "MARGIN")
        protected BigDecimal margin;
        @XmlElement(name = "SPLITNO")
        protected BigDecimal splitno;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "INTBASIS")
        protected String intbasis;
        @XmlElement(name = "TENOR")
        protected BigDecimal tenor;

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
         * Gets the value of the eventseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Sets the value of the eventseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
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
         * Gets the value of the basis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASIS() {
            return basis;
        }

        /**
         * Sets the value of the basis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASIS(String value) {
            this.basis = value;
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
         * Gets the value of the ratetype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATETYPE() {
            return ratetype;
        }

        /**
         * Sets the value of the ratetype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATETYPE(String value) {
            this.ratetype = value;
        }

        /**
         * Gets the value of the codeusage property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCODEUSAGE() {
            return codeusage;
        }

        /**
         * Sets the value of the codeusage property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCODEUSAGE(String value) {
            this.codeusage = value;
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
         * Gets the value of the splitno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPLITNO() {
            return splitno;
        }

        /**
         * Sets the value of the splitno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPLITNO(BigDecimal value) {
            this.splitno = value;
        }

        /**
         * Gets the value of the amount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNT() {
            return amount;
        }

        /**
         * Sets the value of the amount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNT(BigDecimal value) {
            this.amount = value;
        }

        /**
         * Gets the value of the intbasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTBASIS() {
            return intbasis;
        }

        /**
         * Sets the value of the intbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTBASIS(String value) {
            this.intbasis = value;
        }

        /**
         * Gets the value of the tenor property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTENOR() {
            return tenor;
        }

        /**
         * Sets the value of the tenor property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTENOR(BigDecimal value) {
            this.tenor = value;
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
     *         <element name="APPLCHGONROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEWCOMPONENTSALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRTSPAMTAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MATURITYDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRAWDOWNSCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ROLLBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ROLLINSTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERSIONNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SPROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MODETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MATURITYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MATURITYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NOTICEDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPDATEUTILISATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLTAXONROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ICCFROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQUIDATEODSCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCHEDULEBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACTREFUI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MECHANISM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVERMETHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "applchgonroll",
        "newcomponentsallowed",
        "trtspamtas",
        "maturitydays",
        "drawdownschno",
        "rollby",
        "refrate",
        "rollinststatus",
        "contractrefno",
        "versionno",
        "eventseqno",
        "sprollamt",
        "modetype",
        "rollamt",
        "maturitytype",
        "maturitydate",
        "noticedays",
        "updateutilisation",
        "appltaxonroll",
        "iccfrollover",
        "liquidateodschedules",
        "schedulebasis",
        "contractrefui",
        "mechanism",
        "rollovermethod"
    })
    public static class LdtbsContractRollover {

        @XmlElement(name = "APPLCHGONROLL")
        protected String applchgonroll;
        @XmlElement(name = "NEWCOMPONENTSALLOWED")
        protected String newcomponentsallowed;
        @XmlElement(name = "TRTSPAMTAS")
        protected String trtspamtas;
        @XmlElement(name = "MATURITYDAYS")
        protected BigDecimal maturitydays;
        @XmlElement(name = "DRAWDOWNSCHNO")
        protected BigDecimal drawdownschno;
        @XmlElement(name = "ROLLBY")
        protected String rollby;
        @XmlElement(name = "REFRATE")
        protected BigDecimal refrate;
        @XmlElement(name = "ROLLINSTSTATUS")
        protected String rollinststatus;
        @XmlElement(name = "CONTRACTREFNO")
        protected String contractrefno;
        @XmlElement(name = "VERSIONNO")
        protected BigDecimal versionno;
        @XmlElement(name = "EVENTSEQNO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "SPROLLAMT")
        protected BigDecimal sprollamt;
        @XmlElement(name = "MODETYPE")
        protected String modetype;
        @XmlElement(name = "ROLLAMT")
        protected String rollamt;
        @XmlElement(name = "MATURITYTYPE")
        protected String maturitytype;
        @XmlElement(name = "MATURITYDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar maturitydate;
        @XmlElement(name = "NOTICEDAYS")
        protected String noticedays;
        @XmlElement(name = "UPDATEUTILISATION")
        protected String updateutilisation;
        @XmlElement(name = "APPLTAXONROLL")
        protected String appltaxonroll;
        @XmlElement(name = "ICCFROLLOVER")
        protected String iccfrollover;
        @XmlElement(name = "LIQUIDATEODSCHEDULES")
        protected String liquidateodschedules;
        @XmlElement(name = "SCHEDULEBASIS")
        protected String schedulebasis;
        @XmlElement(name = "CONTRACTREFUI")
        protected String contractrefui;
        @XmlElement(name = "MECHANISM")
        protected String mechanism;
        @XmlElement(name = "ROLLOVERMETHOD")
        protected String rollovermethod;

        /**
         * Gets the value of the applchgonroll property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLCHGONROLL() {
            return applchgonroll;
        }

        /**
         * Sets the value of the applchgonroll property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLCHGONROLL(String value) {
            this.applchgonroll = value;
        }

        /**
         * Gets the value of the newcomponentsallowed property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEWCOMPONENTSALLOWED() {
            return newcomponentsallowed;
        }

        /**
         * Sets the value of the newcomponentsallowed property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEWCOMPONENTSALLOWED(String value) {
            this.newcomponentsallowed = value;
        }

        /**
         * Gets the value of the trtspamtas property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRTSPAMTAS() {
            return trtspamtas;
        }

        /**
         * Sets the value of the trtspamtas property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRTSPAMTAS(String value) {
            this.trtspamtas = value;
        }

        /**
         * Gets the value of the maturitydays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMATURITYDAYS() {
            return maturitydays;
        }

        /**
         * Sets the value of the maturitydays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMATURITYDAYS(BigDecimal value) {
            this.maturitydays = value;
        }

        /**
         * Gets the value of the drawdownschno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRAWDOWNSCHNO() {
            return drawdownschno;
        }

        /**
         * Sets the value of the drawdownschno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRAWDOWNSCHNO(BigDecimal value) {
            this.drawdownschno = value;
        }

        /**
         * Gets the value of the rollby property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLBY() {
            return rollby;
        }

        /**
         * Sets the value of the rollby property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLBY(String value) {
            this.rollby = value;
        }

        /**
         * Gets the value of the refrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREFRATE() {
            return refrate;
        }

        /**
         * Sets the value of the refrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREFRATE(BigDecimal value) {
            this.refrate = value;
        }

        /**
         * Gets the value of the rollinststatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLINSTSTATUS() {
            return rollinststatus;
        }

        /**
         * Sets the value of the rollinststatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLINSTSTATUS(String value) {
            this.rollinststatus = value;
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
         * Gets the value of the versionno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVERSIONNO() {
            return versionno;
        }

        /**
         * Sets the value of the versionno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVERSIONNO(BigDecimal value) {
            this.versionno = value;
        }

        /**
         * Gets the value of the eventseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Sets the value of the eventseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
        }

        /**
         * Gets the value of the sprollamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPROLLAMT() {
            return sprollamt;
        }

        /**
         * Sets the value of the sprollamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPROLLAMT(BigDecimal value) {
            this.sprollamt = value;
        }

        /**
         * Gets the value of the modetype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMODETYPE() {
            return modetype;
        }

        /**
         * Sets the value of the modetype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMODETYPE(String value) {
            this.modetype = value;
        }

        /**
         * Gets the value of the rollamt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLAMT() {
            return rollamt;
        }

        /**
         * Sets the value of the rollamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLAMT(String value) {
            this.rollamt = value;
        }

        /**
         * Gets the value of the maturitytype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMATURITYTYPE() {
            return maturitytype;
        }

        /**
         * Sets the value of the maturitytype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMATURITYTYPE(String value) {
            this.maturitytype = value;
        }

        /**
         * Gets the value of the maturitydate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMATURITYDATE() {
            return maturitydate;
        }

        /**
         * Sets the value of the maturitydate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMATURITYDATE(XMLGregorianCalendar value) {
            this.maturitydate = value;
        }

        /**
         * Gets the value of the noticedays property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOTICEDAYS() {
            return noticedays;
        }

        /**
         * Sets the value of the noticedays property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOTICEDAYS(String value) {
            this.noticedays = value;
        }

        /**
         * Gets the value of the updateutilisation property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPDATEUTILISATION() {
            return updateutilisation;
        }

        /**
         * Sets the value of the updateutilisation property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPDATEUTILISATION(String value) {
            this.updateutilisation = value;
        }

        /**
         * Gets the value of the appltaxonroll property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLTAXONROLL() {
            return appltaxonroll;
        }

        /**
         * Sets the value of the appltaxonroll property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLTAXONROLL(String value) {
            this.appltaxonroll = value;
        }

        /**
         * Gets the value of the iccfrollover property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getICCFROLLOVER() {
            return iccfrollover;
        }

        /**
         * Sets the value of the iccfrollover property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setICCFROLLOVER(String value) {
            this.iccfrollover = value;
        }

        /**
         * Gets the value of the liquidateodschedules property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQUIDATEODSCHEDULES() {
            return liquidateodschedules;
        }

        /**
         * Sets the value of the liquidateodschedules property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQUIDATEODSCHEDULES(String value) {
            this.liquidateodschedules = value;
        }

        /**
         * Gets the value of the schedulebasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEBASIS() {
            return schedulebasis;
        }

        /**
         * Sets the value of the schedulebasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEBASIS(String value) {
            this.schedulebasis = value;
        }

        /**
         * Gets the value of the contractrefui property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTREFUI() {
            return contractrefui;
        }

        /**
         * Sets the value of the contractrefui property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTREFUI(String value) {
            this.contractrefui = value;
        }

        /**
         * Gets the value of the mechanism property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMECHANISM() {
            return mechanism;
        }

        /**
         * Sets the value of the mechanism property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMECHANISM(String value) {
            this.mechanism = value;
        }

        /**
         * Gets the value of the rollovermethod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLOVERMETHOD() {
            return rollovermethod;
        }

        /**
         * Sets the value of the rollovermethod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLOVERMETHOD(String value) {
            this.rollovermethod = value;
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
     *         <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCHEDULETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STARTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NOOFSCHEDULES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BASEINDEXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LCY_EQVT_FOR_INDEX_LOANS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "scheduletype",
        "startdate",
        "noofschedules",
        "frequency",
        "frequencyunit",
        "amount",
        "baseindexrate",
        "lcyeqvtforindexloans"
    })
    public static class LdtbsContractSchedules {

        @XmlElement(name = "COMPONENT")
        protected String component;
        @XmlElement(name = "SCHEDULETYPE")
        protected String scheduletype;
        @XmlElement(name = "STARTDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar startdate;
        @XmlElement(name = "NOOFSCHEDULES")
        protected BigDecimal noofschedules;
        @XmlElement(name = "FREQUENCY")
        protected String frequency;
        @XmlElement(name = "FREQUENCYUNIT")
        protected BigDecimal frequencyunit;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "BASEINDEXRATE")
        protected BigDecimal baseindexrate;
        @XmlElement(name = "LCY_EQVT_FOR_INDEX_LOANS")
        protected BigDecimal lcyeqvtforindexloans;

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
         * Gets the value of the scheduletype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULETYPE() {
            return scheduletype;
        }

        /**
         * Sets the value of the scheduletype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULETYPE(String value) {
            this.scheduletype = value;
        }

        /**
         * Gets the value of the startdate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTARTDATE() {
            return startdate;
        }

        /**
         * Sets the value of the startdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTARTDATE(XMLGregorianCalendar value) {
            this.startdate = value;
        }

        /**
         * Gets the value of the noofschedules property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFSCHEDULES() {
            return noofschedules;
        }

        /**
         * Sets the value of the noofschedules property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFSCHEDULES(BigDecimal value) {
            this.noofschedules = value;
        }

        /**
         * Gets the value of the frequency property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQUENCY() {
            return frequency;
        }

        /**
         * Sets the value of the frequency property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQUENCY(String value) {
            this.frequency = value;
        }

        /**
         * Gets the value of the frequencyunit property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFREQUENCYUNIT() {
            return frequencyunit;
        }

        /**
         * Sets the value of the frequencyunit property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFREQUENCYUNIT(BigDecimal value) {
            this.frequencyunit = value;
        }

        /**
         * Gets the value of the amount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNT() {
            return amount;
        }

        /**
         * Sets the value of the amount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNT(BigDecimal value) {
            this.amount = value;
        }

        /**
         * Gets the value of the baseindexrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBASEINDEXRATE() {
            return baseindexrate;
        }

        /**
         * Sets the value of the baseindexrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBASEINDEXRATE(BigDecimal value) {
            this.baseindexrate = value;
        }

        /**
         * Gets the value of the lcyeqvtforindexloans property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLCYEQVTFORINDEXLOANS() {
            return lcyeqvtforindexloans;
        }

        /**
         * Sets the value of the lcyeqvtforindexloans property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLCYEQVTFORINDEXLOANS(BigDecimal value) {
            this.lcyeqvtforindexloans = value;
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
     *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MODULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "dcn",
        "referenceno",
        "module",
        "message"
    })
    public static class MstbsDlyMsgOut {

        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "DCN", required = true)
        protected String dcn;
        @XmlElement(name = "REFERENCE_NO")
        protected String referenceno;
        @XmlElement(name = "MODULE")
        protected String module;
        @XmlElement(name = "MESSAGE")
        protected String message;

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
         * Gets the value of the dcn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDCN() {
            return dcn;
        }

        /**
         * Sets the value of the dcn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDCN(String value) {
            this.dcn = value;
        }

        /**
         * Gets the value of the referenceno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFERENCENO() {
            return referenceno;
        }

        /**
         * Sets the value of the referenceno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFERENCENO(String value) {
            this.referenceno = value;
        }

        /**
         * Gets the value of the module property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMODULE() {
            return module;
        }

        /**
         * Sets the value of the module property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMODULE(String value) {
            this.module = value;
        }

        /**
         * Gets the value of the message property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMESSAGE() {
            return message;
        }

        /**
         * Sets the value of the message property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMESSAGE(String value) {
            this.message = value;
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
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="DTOFCHNG" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EVNTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "esn",
        "scomp",
        "duedt",
        "dtofchng",
        "evntcd"
    })
    public static class ScheduleDates {

        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "SCOMP")
        protected String scomp;
        @XmlElement(name = "DUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar duedt;
        @XmlElement(name = "DTOFCHNG")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar dtofchng;
        @XmlElement(name = "EVNTCD")
        protected String evntcd;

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
         * Gets the value of the scomp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCOMP() {
            return scomp;
        }

        /**
         * Sets the value of the scomp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCOMP(String value) {
            this.scomp = value;
        }

        /**
         * Gets the value of the duedt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDUEDT() {
            return duedt;
        }

        /**
         * Sets the value of the duedt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDUEDT(XMLGregorianCalendar value) {
            this.duedt = value;
        }

        /**
         * Gets the value of the dtofchng property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDTOFCHNG() {
            return dtofchng;
        }

        /**
         * Sets the value of the dtofchng property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDTOFCHNG(XMLGregorianCalendar value) {
            this.dtofchng = value;
        }

        /**
         * Gets the value of the evntcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNTCD() {
            return evntcd;
        }

        /**
         * Sets the value of the evntcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNTCD(String value) {
            this.evntcd = value;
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
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CCYAMTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOTAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Schedule-Hist-Detail" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CCYAMTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "esn",
        "duedt",
        "ccyamtdue",
        "totamtdue",
        "totamtsettl",
        "totadjamt",
        "scheduleHistDetail"
    })
    public static class ScheduleHistSummary {

        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "DUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar duedt;
        @XmlElement(name = "CCYAMTDUE")
        protected String ccyamtdue;
        @XmlElement(name = "TOTAMTDUE")
        protected BigDecimal totamtdue;
        @XmlElement(name = "TOTAMTSETTL")
        protected BigDecimal totamtsettl;
        @XmlElement(name = "TOTADJAMT")
        protected BigDecimal totadjamt;
        @XmlElement(name = "Schedule-Hist-Detail")
        protected List<ContractFullType.ScheduleHistSummary.ScheduleHistDetail> scheduleHistDetail;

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
         * Gets the value of the duedt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDUEDT() {
            return duedt;
        }

        /**
         * Sets the value of the duedt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDUEDT(XMLGregorianCalendar value) {
            this.duedt = value;
        }

        /**
         * Gets the value of the ccyamtdue property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYAMTDUE() {
            return ccyamtdue;
        }

        /**
         * Sets the value of the ccyamtdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYAMTDUE(String value) {
            this.ccyamtdue = value;
        }

        /**
         * Gets the value of the totamtdue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTDUE() {
            return totamtdue;
        }

        /**
         * Sets the value of the totamtdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTDUE(BigDecimal value) {
            this.totamtdue = value;
        }

        /**
         * Gets the value of the totamtsettl property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTSETTL() {
            return totamtsettl;
        }

        /**
         * Sets the value of the totamtsettl property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTSETTL(BigDecimal value) {
            this.totamtsettl = value;
        }

        /**
         * Gets the value of the totadjamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTADJAMT() {
            return totadjamt;
        }

        /**
         * Sets the value of the totadjamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTADJAMT(BigDecimal value) {
            this.totadjamt = value;
        }

        /**
         * Gets the value of the scheduleHistDetail property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the scheduleHistDetail property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getScheduleHistDetail().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ContractFullType.ScheduleHistSummary.ScheduleHistDetail }
         * 
         * 
         * @return
         *     The value of the scheduleHistDetail property.
         */
        public List<ContractFullType.ScheduleHistSummary.ScheduleHistDetail> getScheduleHistDetail() {
            if (scheduleHistDetail == null) {
                scheduleHistDetail = new ArrayList<>();
            }
            return this.scheduleHistDetail;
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
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CCYAMTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "esn",
            "scomp",
            "duedt",
            "ccyamtdue",
            "amtdue",
            "amtsettl",
            "adjamt"
        })
        public static class ScheduleHistDetail {

            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "SCOMP")
            protected String scomp;
            @XmlElement(name = "DUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedt;
            @XmlElement(name = "CCYAMTDUE")
            protected String ccyamtdue;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "ADJAMT")
            protected BigDecimal adjamt;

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
             * Gets the value of the scomp property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCOMP() {
                return scomp;
            }

            /**
             * Sets the value of the scomp property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCOMP(String value) {
                this.scomp = value;
            }

            /**
             * Gets the value of the duedt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDUEDT() {
                return duedt;
            }

            /**
             * Sets the value of the duedt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDUEDT(XMLGregorianCalendar value) {
                this.duedt = value;
            }

            /**
             * Gets the value of the ccyamtdue property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCCYAMTDUE() {
                return ccyamtdue;
            }

            /**
             * Sets the value of the ccyamtdue property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCCYAMTDUE(String value) {
                this.ccyamtdue = value;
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
             * Gets the value of the amtsettl property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTL() {
                return amtsettl;
            }

            /**
             * Sets the value of the amtsettl property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTL(BigDecimal value) {
                this.amtsettl = value;
            }

            /**
             * Gets the value of the adjamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJAMT() {
                return adjamt;
            }

            /**
             * Sets the value of the adjamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJAMT(BigDecimal value) {
                this.adjamt = value;
            }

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
     *         <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CCYAMTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOTAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SUBAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PAYDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="Schedule-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUBAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="BVADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PAY_RECEIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Schedule-Settlements" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CCYSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCTSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRNACCTSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LCYEQUIVSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "duedt",
        "ccyamtdue",
        "totamtdue",
        "totamtsettl",
        "totadjamt",
        "subamt",
        "paydue",
        "scheduleDetails",
        "scheduleSettlements"
    })
    public static class ScheduleSummary {

        @XmlElement(name = "DUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar duedt;
        @XmlElement(name = "CCYAMTDUE")
        protected String ccyamtdue;
        @XmlElement(name = "TOTAMTDUE")
        protected BigDecimal totamtdue;
        @XmlElement(name = "TOTAMTSETTL")
        protected BigDecimal totamtsettl;
        @XmlElement(name = "TOTADJAMT")
        protected BigDecimal totadjamt;
        @XmlElement(name = "SUBAMT")
        protected BigDecimal subamt;
        @XmlElement(name = "PAYDUE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar paydue;
        @XmlElement(name = "Schedule-Details")
        protected List<ContractFullType.ScheduleSummary.ScheduleDetails> scheduleDetails;
        @XmlElement(name = "Schedule-Settlements")
        protected List<ContractFullType.ScheduleSummary.ScheduleSettlements> scheduleSettlements;

        /**
         * Gets the value of the duedt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDUEDT() {
            return duedt;
        }

        /**
         * Sets the value of the duedt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDUEDT(XMLGregorianCalendar value) {
            this.duedt = value;
        }

        /**
         * Gets the value of the ccyamtdue property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYAMTDUE() {
            return ccyamtdue;
        }

        /**
         * Sets the value of the ccyamtdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYAMTDUE(String value) {
            this.ccyamtdue = value;
        }

        /**
         * Gets the value of the totamtdue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTDUE() {
            return totamtdue;
        }

        /**
         * Sets the value of the totamtdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTDUE(BigDecimal value) {
            this.totamtdue = value;
        }

        /**
         * Gets the value of the totamtsettl property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTSETTL() {
            return totamtsettl;
        }

        /**
         * Sets the value of the totamtsettl property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTSETTL(BigDecimal value) {
            this.totamtsettl = value;
        }

        /**
         * Gets the value of the totadjamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTADJAMT() {
            return totadjamt;
        }

        /**
         * Sets the value of the totadjamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTADJAMT(BigDecimal value) {
            this.totadjamt = value;
        }

        /**
         * Gets the value of the subamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSUBAMT() {
            return subamt;
        }

        /**
         * Sets the value of the subamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSUBAMT(BigDecimal value) {
            this.subamt = value;
        }

        /**
         * Gets the value of the paydue property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPAYDUE() {
            return paydue;
        }

        /**
         * Sets the value of the paydue property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPAYDUE(XMLGregorianCalendar value) {
            this.paydue = value;
        }

        /**
         * Gets the value of the scheduleDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the scheduleDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getScheduleDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ContractFullType.ScheduleSummary.ScheduleDetails }
         * 
         * 
         * @return
         *     The value of the scheduleDetails property.
         */
        public List<ContractFullType.ScheduleSummary.ScheduleDetails> getScheduleDetails() {
            if (scheduleDetails == null) {
                scheduleDetails = new ArrayList<>();
            }
            return this.scheduleDetails;
        }

        /**
         * Gets the value of the scheduleSettlements property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the scheduleSettlements property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getScheduleSettlements().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ContractFullType.ScheduleSummary.ScheduleSettlements }
         * 
         * 
         * @return
         *     The value of the scheduleSettlements property.
         */
        public List<ContractFullType.ScheduleSummary.ScheduleSettlements> getScheduleSettlements() {
            if (scheduleSettlements == null) {
                scheduleSettlements = new ArrayList<>();
            }
            return this.scheduleSettlements;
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
         *         <element name="SCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUBAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="BVADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PAY_RECEIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "scomp",
            "amtdue",
            "amtsettl",
            "adjamt",
            "subamt",
            "bvadjamt",
            "payreceive"
        })
        public static class ScheduleDetails {

            @XmlElement(name = "SCOMP")
            protected String scomp;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "ADJAMT")
            protected BigDecimal adjamt;
            @XmlElement(name = "SUBAMT")
            protected BigDecimal subamt;
            @XmlElement(name = "BVADJAMT")
            protected BigDecimal bvadjamt;
            @XmlElement(name = "PAY_RECEIVE")
            protected String payreceive;

            /**
             * Gets the value of the scomp property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCOMP() {
                return scomp;
            }

            /**
             * Sets the value of the scomp property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCOMP(String value) {
                this.scomp = value;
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
             * Gets the value of the amtsettl property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTL() {
                return amtsettl;
            }

            /**
             * Sets the value of the amtsettl property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTL(BigDecimal value) {
                this.amtsettl = value;
            }

            /**
             * Gets the value of the adjamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJAMT() {
                return adjamt;
            }

            /**
             * Sets the value of the adjamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJAMT(BigDecimal value) {
                this.adjamt = value;
            }

            /**
             * Gets the value of the subamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUBAMT() {
                return subamt;
            }

            /**
             * Sets the value of the subamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUBAMT(BigDecimal value) {
                this.subamt = value;
            }

            /**
             * Gets the value of the bvadjamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getBVADJAMT() {
                return bvadjamt;
            }

            /**
             * Sets the value of the bvadjamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setBVADJAMT(BigDecimal value) {
                this.bvadjamt = value;
            }

            /**
             * Gets the value of the payreceive property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYRECEIVE() {
                return payreceive;
            }

            /**
             * Sets the value of the payreceive property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYRECEIVE(String value) {
                this.payreceive = value;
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
         *         <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CCYSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCTSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRNACCTSETTLED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LCYEQUIVSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "duedt",
            "paiddt",
            "esn",
            "ccysettled",
            "acctsettled",
            "brnacctsettled",
            "lcyequivsettled",
            "amtsettled",
            "basisamt",
            "lcyeqv"
        })
        public static class ScheduleSettlements {

            @XmlElement(name = "COMPONENT")
            protected String component;
            @XmlElement(name = "DUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedt;
            @XmlElement(name = "PAIDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar paiddt;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "CCYSETTLED")
            protected String ccysettled;
            @XmlElement(name = "ACCTSETTLED")
            protected String acctsettled;
            @XmlElement(name = "BRNACCTSETTLED")
            protected String brnacctsettled;
            @XmlElement(name = "LCYEQUIVSETTLED")
            protected BigDecimal lcyequivsettled;
            @XmlElement(name = "AMTSETTLED")
            protected BigDecimal amtsettled;
            @XmlElement(name = "BASISAMT")
            protected BigDecimal basisamt;
            @XmlElement(name = "LCYEQV")
            protected BigDecimal lcyeqv;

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
             * Gets the value of the duedt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDUEDT() {
                return duedt;
            }

            /**
             * Sets the value of the duedt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDUEDT(XMLGregorianCalendar value) {
                this.duedt = value;
            }

            /**
             * Gets the value of the paiddt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getPAIDDT() {
                return paiddt;
            }

            /**
             * Sets the value of the paiddt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setPAIDDT(XMLGregorianCalendar value) {
                this.paiddt = value;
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
             * Gets the value of the ccysettled property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCCYSETTLED() {
                return ccysettled;
            }

            /**
             * Sets the value of the ccysettled property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCCYSETTLED(String value) {
                this.ccysettled = value;
            }

            /**
             * Gets the value of the acctsettled property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCTSETTLED() {
                return acctsettled;
            }

            /**
             * Sets the value of the acctsettled property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCTSETTLED(String value) {
                this.acctsettled = value;
            }

            /**
             * Gets the value of the brnacctsettled property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBRNACCTSETTLED() {
                return brnacctsettled;
            }

            /**
             * Sets the value of the brnacctsettled property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBRNACCTSETTLED(String value) {
                this.brnacctsettled = value;
            }

            /**
             * Gets the value of the lcyequivsettled property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYEQUIVSETTLED() {
                return lcyequivsettled;
            }

            /**
             * Sets the value of the lcyequivsettled property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYEQUIVSETTLED(BigDecimal value) {
                this.lcyequivsettled = value;
            }

            /**
             * Gets the value of the amtsettled property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTLED() {
                return amtsettled;
            }

            /**
             * Sets the value of the amtsettled property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTLED(BigDecimal value) {
                this.amtsettled = value;
            }

            /**
             * Gets the value of the basisamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getBASISAMT() {
                return basisamt;
            }

            /**
             * Sets the value of the basisamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setBASISAMT(BigDecimal value) {
                this.basisamt = value;
            }

            /**
             * Gets the value of the lcyeqv property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYEQV() {
                return lcyeqv;
            }

            /**
             * Sets the value of the lcyeqv property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYEQV(BigDecimal value) {
                this.lcyeqv = value;
            }

        }

    }

}
