package org.springframework.integration.samples.loanbroker.rest;

import org.springframework.integration.samples.loanbroker.gateway.LoanBrokerGateway;
import org.springframework.integration.samples.loanbroker.domain.LoanQuote;
import org.springframework.integration.samples.loanbroker.domain.LoanRequest;

import java.util.List;

public class LoanBrokerController {

    private final LoanBrokerGateway gateway;

    public LoanBrokerController(LoanBrokerGateway gateway) {
        this.gateway = gateway;
    }

    public LoanQuote best(LoanRequest request) {
        return gateway.getBestLoanQuote(request);
    }

    public List<LoanQuote> all(LoanRequest request) {
        return gateway.getAllLoanQuotes(request);
    }
}