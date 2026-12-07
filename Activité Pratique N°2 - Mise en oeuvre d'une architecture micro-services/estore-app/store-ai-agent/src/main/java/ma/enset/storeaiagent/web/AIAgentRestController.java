package ma.enset.storeaiagent.web;

import ma.enset.storeaiagent.agents.BankAiAgent;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;

@RestController
public class AIAgentRestController {

    private final BankAiAgent bankAiAgent;

    public AIAgentRestController(BankAiAgent bankAiAgent){
        this.bankAiAgent = bankAiAgent;
    }

    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(String query){
        return bankAiAgent.chat(query);
    }
}
