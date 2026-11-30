package com.agent.orchestrator.state;

import java.util.Map;
import java.util.Optional;

import org.bsc.langgraph4j.state.AgentState;

import lombok.Getter;
import lombok.Setter;

@Setter 
@Getter 
public class BankingAgentState extends AgentState {

    public static final String SCHEMA = null;
    public BankingAgentState(Map<String, Object> initData) {
        super(initData);
        //TODO Auto-generated constructor stub
    }
    private String selectedAgent;
    private String finalResponse;
    private Optional<String> nextAgent;
    private String message;
    private String convertionHistoryId;

}
