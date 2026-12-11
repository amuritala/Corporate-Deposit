
package com.techstack.corebanking.Servides;


import com.techstack.corebanking.dto.CorporateDepositRequest;
import com.techstack.corebanking.dto.QueryCorpDepositRquest;
import com.techstack.corebanking.stub.*;
import com.techstack.corebanking.util.DataConverterXmlGre;
import com.techstack.corebanking.util.RequestUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import javax.xml.datatype.XMLGregorianCalendar;

@Service
public class CorporateDepositService {

    @Autowired
    private Jaxb2Marshaller marshaller;

    @Autowired
    private RequestUtil requestUtil;

    @Value("${fcubs.corporateServiceUrl}")
    private  String CORPORATE_SERVICE_URL;

    private WebServiceTemplate template;


    public CREATECONTRACTFSFSRES CreateCorpDeposit (CorporateDepositRequest request) {

        CREATECONTRACTFSFSREQ fcubsMainHeader = new CREATECONTRACTFSFSREQ();
        FCUBSHEADERType fcubsHeader = requestUtil.createHeader();
        fcubsHeader.setOPERATION("CreateContract");
        fcubsHeader.setBRANCH(request.getBrncde());

        fcubsMainHeader.setFCUBSHEADER(fcubsHeader);


        XMLGregorianCalendar valdt ;
        XMLGregorianCalendar bookdt;
        XMLGregorianCalendar orginalstdt;
        XMLGregorianCalendar maldt;


        ContractFullType contractFullType = new ContractFullType();
        contractFullType.setVERSIONNO(request.getVersionno());
        contractFullType.setEVENTSEQNO(request.getEventseqno());
        contractFullType.setBRNCDE(request.getBrncde());
        contractFullType.setPRDCDCP(request.getProdcd());
        contractFullType.setPRODUCTTYPE("D");
        contractFullType.setPAYMENTMETHOD("B");
        contractFullType.setROLLOVERALLOWED(request.getRolloverallowed());
        contractFullType.setCUSTOMERNUM(request.getCustomernum());
        contractFullType.setCURRENCY(request.getCurrency());
        contractFullType.setAMOUNT(request.getAmount());
        contractFullType.setLCYAMOUNT(request.getLcyamount());

        if (request.getOriginalstartdate() != null ) {

            try {
                orginalstdt = DataConverterXmlGre.convertToXmlCalendar(request.getOriginalstartdate());
                contractFullType.setORIGINALSTARTDATE(orginalstdt);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (request.getBookingdate() != null ) {

            try {
                bookdt = DataConverterXmlGre.convertToXmlCalendar(request.getBookingdate());
                contractFullType.setBOOKINGDATE(bookdt);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (request.getValuedate() != null ) {

            try {
                valdt = DataConverterXmlGre.convertToXmlCalendar(request.getValuedate());
                contractFullType.setVALUEDATE(valdt);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (request.getMaturitydate() != null ) {

            try {
                maldt = DataConverterXmlGre.convertToXmlCalendar(request.getMaturitydate());
                contractFullType.setMATURITYDATE(maldt);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }


        contractFullType.setMATURITYTYPE("F");
        contractFullType.setTENOR(request.getTenor());
        contractFullType.setMAINCOMP(request.getMaincomp());
        contractFullType.setCRACC(request.getCracc());
        contractFullType.setCRBRN(request.getCrbrn());
        contractFullType.setAMTSTTLACY(request.getAmtsttlacy());
        contractFullType.setDBTACC(request.getDbtacc());
        contractFullType.setDBTBRN(request.getDbtbrn());
        contractFullType.setDFLTSETTLECCY(request.getCurrency());
        contractFullType.setDRSETLCCY(request.getCurrency());



        contractFullType.setCONTREFNO(request.getContrefno());
        contractFullType.setUSERREFNO(request.getUserrefno());
        contractFullType.setTXTSCHEME("WITHOL");


        CREATECONTRACTFSFSREQ.FCUBSBODY flexbosy = new CREATECONTRACTFSFSREQ.FCUBSBODY();
        flexbosy.setLdtbsContractMasterFull(contractFullType) ;
        fcubsMainHeader.setFCUBSBODY(flexbosy);
        template = new WebServiceTemplate(marshaller);
        CREATECONTRACTFSFSRES response = (CREATECONTRACTFSFSRES) template.marshalSendAndReceive(CORPORATE_SERVICE_URL,fcubsMainHeader);
        return response ;


    }
     public QUERYCONTRACTIOFSRES QueryCorpDeposit(QueryCorpDepositRquest request) {

         QUERYCONTRACTIOFSREQ fcubsMainHeader = new QUERYCONTRACTIOFSREQ();
         FCUBSHEADERType fcubsHeader = requestUtil.createHeader();
         fcubsHeader.setOPERATION("QueryContract");
         fcubsMainHeader.setFCUBSHEADER(fcubsHeader);

         ContractQueryIOType querycorp  = new ContractQueryIOType();
         querycorp.setCONTREFNO(request.getContrefno());
         querycorp.setLDCONTREFNO(request.getLdcontrefno());

         QUERYCONTRACTIOFSREQ.FCUBSBODY flexbosy = new QUERYCONTRACTIOFSREQ.FCUBSBODY();
         flexbosy.setLdtbsContractMasterIO(querycorp);
         fcubsMainHeader.setFCUBSBODY(flexbosy);
         template = new WebServiceTemplate(marshaller);
         QUERYCONTRACTIOFSRES response = (QUERYCONTRACTIOFSRES) template.marshalSendAndReceive(CORPORATE_SERVICE_URL,fcubsMainHeader);
         return response ;


     }

     public MODIFYCONTRACTFSFSRES modifyCorp(CorporateDepositRequest request){

         MODIFYCONTRACTFSFSREQ fcubsMainHeader = new MODIFYCONTRACTFSFSREQ();
         FCUBSHEADERType fcubsHeader = requestUtil.createHeader();
         fcubsHeader.setOPERATION("QueryContract");
         fcubsMainHeader.setFCUBSHEADER(fcubsHeader);
         ContractFullType contractFullType = new ContractFullType();
         contractFullType.setPRDCDCP(request.getProdcd());
         contractFullType.setVERSIONNO(request.getVersionno());
         contractFullType.setEVENTSEQNO(request.getEventseqno());
         contractFullType.setBRNCDE(request.getBrncde());
         contractFullType.setCUSTOMERNUM(request.getCustomernum());
         contractFullType.setCURRENCY(request.getCurrency());
         contractFullType.setAMOUNT(request.getAmount());
         contractFullType.setCONTREFNO(request.getContrefno());
         contractFullType.setROLLOVERALLOWED(request.getRolloverallowed());
         contractFullType.setUSERREFNO(request.getUserrefno());
         contractFullType.setLCYAMOUNT(request.getLcyamount());
         contractFullType.setMATURITYTYPE("F");
         contractFullType.setMAINCOMP(request.getMaincomp());
         contractFullType.setCRACC(request.getCracc());
         contractFullType.setCRBRN(request.getCrbrn());
         contractFullType.setTENOR(request.getTenor());
         contractFullType.setAMTSTTLACY(request.getAmtsttlacy());
         contractFullType.setDBTACC(request.getDbtacc());
         contractFullType.setDBTBRN(request.getDbtbrn());


         MODIFYCONTRACTFSFSREQ.FCUBSBODY flexbosy = new MODIFYCONTRACTFSFSREQ.FCUBSBODY();
         flexbosy.setLdtbsContractMasterFull(contractFullType);
         fcubsMainHeader.setFCUBSBODY(flexbosy);
         template = new WebServiceTemplate(marshaller);
         MODIFYCONTRACTFSFSRES response = (MODIFYCONTRACTFSFSRES) template.marshalSendAndReceive(CORPORATE_SERVICE_URL,fcubsMainHeader);
         return response ;

     }

}
