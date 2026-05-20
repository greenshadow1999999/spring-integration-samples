package org.springframework.integration.samples.loanbroker.gateway;

import java.util.List;
import org.springframework.integration.samples.loanbroker.domain.LoanQuote;
import org.springframework.integration.samples.loanbroker.domain.LoanRequest;

public interface LoanBrokerGateway {

	LoanQuote getBestLoanQuote(LoanRequest loanRequest);

	List<LoanQuote> getAllLoanQuotes(LoanRequest loanRequest);
}