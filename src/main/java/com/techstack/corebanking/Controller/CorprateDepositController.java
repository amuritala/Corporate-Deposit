package com.techstack.corebanking.Controller;


import com.techstack.corebanking.Servides.CorporateDepositService;
import com.techstack.corebanking.dto.CorporateDepositRequest;
import com.techstack.corebanking.dto.QueryCorpDepositRquest;
import com.techstack.corebanking.stub.CREATECONTRACTFSFSRES;
import com.techstack.corebanking.stub.MODIFYCONTRACTFSFSRES;
import com.techstack.corebanking.stub.QUERYCONTRACTIOFSRES;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;


@RestController
public class CorprateDepositController {

    @Autowired
    private CorporateDepositService corporatedepositservice ;


    @PostMapping("/api/v1/bookCorpDeposit")
    public CREATECONTRACTFSFSRES CreateCustomer (@Valid @RequestBody CorporateDepositRequest customercreaterequest) {
        CREATECONTRACTFSFSRES responseMsg =  corporatedepositservice.CreateCorpDeposit(customercreaterequest);
        return responseMsg;

    }

    @PostMapping("/api/v1/queryCorpDeposit")
    public QUERYCONTRACTIOFSRES     QueryCorp (@Valid @RequestBody QueryCorpDepositRquest request) {
        QUERYCONTRACTIOFSRES responseMsg =  corporatedepositservice.QueryCorpDeposit(request);
        return responseMsg;

    }


    @PostMapping("/api/v1/modifyCorpDeposit")
    public MODIFYCONTRACTFSFSRES modifyCorp (@Valid @RequestBody CorporateDepositRequest request) {
        MODIFYCONTRACTFSFSRES responseMsg =  corporatedepositservice.modifyCorp(request);
        return responseMsg;

    }



}
