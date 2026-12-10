package ma.enset.storeaiagent.web;

import ma.enset.storeaiagent.agents.StoreAiAgent;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AIAgentRestController {

    private final StoreAiAgent storeAiAgent;

    public AIAgentRestController(StoreAiAgent storeAiAgent){
        this.storeAiAgent = storeAiAgent;
    }

    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(String query){
        return storeAiAgent.chat(query);
    }
}
