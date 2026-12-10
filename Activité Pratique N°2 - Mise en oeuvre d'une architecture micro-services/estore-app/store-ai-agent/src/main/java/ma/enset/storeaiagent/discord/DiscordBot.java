package ma.enset.storeaiagent.discord;

import com.zgamelogic.discord.annotations.DiscordController;
import com.zgamelogic.discord.annotations.DiscordMapping;
import ma.enset.storeaiagent.agents.StoreAiAgent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

@DiscordController
public class DiscordBot {

    private StoreAiAgent storeAiAgent;

    public DiscordBot(StoreAiAgent storeAiAgent){
        this.storeAiAgent = storeAiAgent;
    }

    @DiscordMapping
    public void chat(MessageReceivedEvent event){
        if(event.getAuthor().isBot())
            return;
        String query = event.getMessage().getContentRaw();
        String response = storeAiAgent.chat(query);
        event.getChannel().sendMessage(response).queue();
    }


}
