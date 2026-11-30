package com.agent.orchestrator.config;

import org.bsc.langgraph4j.CompiledGraph;
import org.bsc.langgraph4j.GraphStateException;
import org.bsc.langgraph4j.StateGraph;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

import com.agent.orchestrator.nodes.GraphNodes;
import com.agent.orchestrator.state.BankingAgentState;
import static org.bsc.langgraph4j.action.AsyncNodeAction.node_async;
import static org.bsc.langgraph4j.action.AsyncEdgeAction.edge_async;
import static org.bsc.langgraph4j.StateGraph.START;
import static org.bsc.langgraph4j.StateGraph.END;
@Configuration 
public class BankingGraph {
    

     @Bean
    public CompiledGraph<BankingAgentState> bankingWorkflow(
            GraphNodes nodes
    ) throws GraphStateException {

        StateGraph<BankingAgentState> graph =
                new StateGraph<BankingAgentState>(
                      Map.of(),
                        BankingAgentState::new
                );

        // 1. Register nodes
        graph.addNode("supervisor", node_async(supervisorAgentState -> nodes.supervisorNode(supervisorAgentState)));

        graph.addNode("router", node_async(routerAgentState -> nodes.router(routerAgentState)));

        graph.addNode("account_agent", node_async(accountAgentState -> nodes.accountNode(accountAgentState)));

        graph.addNode("transaction_agent", node_async(transactionAgentState -> nodes.transactionNode(transactionAgentState)));

        graph.addNode("result_synthesis", node_async(synthesisAgentState -> nodes.synthesisNode(synthesisAgentState)));

        // 2. Define starting point
        graph.addEdge(START, "supervisor");

        // 3. Supervisor creates an execution plan
        graph.addEdge("supervisor", "router");

        // 4. Router selects the appropriate agent
        graph.addConditionalEdges(
                "router",
                edge_async(routerAgentState -> {
                        Map<String, Object> routingDecision = nodes.router(routerAgentState);
                        Object nextNode = routingDecision != null ? routingDecision.getOrDefault("next", END) : END;
                        return String.valueOf(nextNode);
                }),
                Map.of(
                        "account_agent", "account_agent",
                        "transaction_agent", "transaction_agent",
                        "end", END
                )
        );

        // 5. Agent execution goes to result synthesis
        graph.addEdge("account_agent", "result_synthesis");

        graph.addEdge("transaction_agent", "result_synthesis");

        // 6. Finish workflow
        graph.addEdge("result_synthesis", END);

        // 7. Compile graph
        return graph.compile();
    }
}