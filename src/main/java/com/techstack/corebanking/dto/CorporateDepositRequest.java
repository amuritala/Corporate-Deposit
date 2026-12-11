package com.techstack.corebanking.dto;


import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CorporateDepositRequest {

    private BigDecimal versionno;
    private BigDecimal eventseqno;
    private String brncde;
    private String prodcd;
    private String customernum;
    private String currency;
    private BigDecimal amount;
   // private XMLGregorianCalendar valuedate;
    private String contrefno;
    private String rolloverallowed;
    private String userrefno;
    private BigDecimal lcyamount;
    private String maturitytype;
    private String maincomp;
    private String cracc;
    private String crbrn;
    private BigDecimal tenor;
    private BigDecimal amtsttlacy;
    private String dbtacc;
    private String dbtbrn;

    private XMLGregorianCalendar originalstartdate;
    private XMLGregorianCalendar bookingdate;
    private XMLGregorianCalendar valuedate;
    private XMLGregorianCalendar maturitydate;



}
