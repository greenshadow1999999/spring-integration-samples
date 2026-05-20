package org.springframework.integration.samples.loanbroker;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.integration.samples.loanbroker.gateway.LoanBrokerGateway;
import org.springframework.integration.samples.loanbroker.domain.LoanRequest;
import org.springframework.integration.samples.loanbroker.domain.LoanQuote;

import java.io.OutputStream;
import java.net.InetSocketAddress;

public class LoanBrokerHttpDemo {

    public static void main(String[] args) throws Exception {

        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext(
                        "META-INF/spring/integration/bootstrap-config/stubbed-loan-broker.xml");

        LoanBrokerGateway gateway =
                context.getBean(LoanBrokerGateway.class);

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/loan/best", exchange -> {

            if ("POST".equals(exchange.getRequestMethod())) {

                LoanRequest request = new LoanRequest();
                request.setCustomer(new org.springframework.integration.samples.loanbroker.domain.Customer());

                LoanQuote result = gateway.getBestLoanQuote(request);

                String response = result.toString();

                exchange.sendResponseHeaders(200, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        });

        server.start();

        System.out.println("Server running on http://localhost:8080");
    }
}