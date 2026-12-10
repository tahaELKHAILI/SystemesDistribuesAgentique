package ma.enset.storeaiagent.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;

@Component
public class StoreAiAgent {

    private ChatClient chatClient;

    public StoreAiAgent(ChatClient.Builder chatClientBuilder, ToolCallbackProvider tools){
        this.chatClient = chatClientBuilder
                .defaultSystem("""
                        You are an assistant who is supposed to be helping with management of products
                        customers and bills.
                        """)
                .defaultTools(tools)
                .build();
    }

    public String chat(String query){
        return this.chatClient.prompt(query).call().content();
    }
}
