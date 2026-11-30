package com.agent.orchestrator.nodes;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.agent.orchestrator.agents.AccountAgent;
import com.agent.orchestrator.agents.ResultSynthesisAgent;
import com.agent.orchestrator.agents.SupervisorAgent;
import com.agent.orchestrator.agents.TransactionAgent;
import com.agent.orchestrator.state.BankingAgentState;

import lombok.RequiredArgsConstructor;

@Component 
@RequiredArgsConstructor 
public class GraphNodes {
    
    private final SupervisorAgent supervisorAgent;
    private final AccountAgent accountAgent;
    private final TransactionAgent transactionAgent;
    private final ResultSynthesisAgent synthesisAgent;

    public Map<String,Object> supervisorNode(BankingAgentState bankingAgentState) {
        return supervisorAgent.execute(bankingAgentState);
    }

    public Map<String,Object> router(BankingAgentState bankingAgentState){
        String nextAgent = bankingAgentState.getNextAgent().orElse("end");
        return Map.of(
            "nextAgent", nextAgent
        );
    }

    public String rout(BankingAgentState bankingAgentState) {
        return bankingAgentState.getNextAgent().orElse("end");
    }

    public Map<String,Object> accountNode(BankingAgentState bankingAgentState) {
        return accountAgent.execute(bankingAgentState);
    }

    public Map<String,Object> transactionNode(BankingAgentState bankingAgentState) {
        return transactionAgent.execute(bankingAgentState);
    }

    public Map<String,Object> synthesisNode(BankingAgentState bankingAgentState) {
        return synthesisAgent.execute(bankingAgentState);
    }
}
