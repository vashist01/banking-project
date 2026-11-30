package com.agent.orchestrator.agents;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.agent.orchestrator.state.BankingAgentState;

import lombok.RequiredArgsConstructor;
@Component 
@RequiredArgsConstructor 
public class TransactionAgent {

    public Map<String, Object> execute(BankingAgentState bankingAgentState) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }
    
}
