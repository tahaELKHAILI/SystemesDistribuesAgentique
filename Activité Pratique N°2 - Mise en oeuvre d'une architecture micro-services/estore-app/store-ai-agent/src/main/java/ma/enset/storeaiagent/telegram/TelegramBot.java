package ma.enset.storeaiagent.telegram;

import jakarta.annotation.PostConstruct;
import ma.enset.storeaiagent.agents.StoreAiAgent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Component
public class TelegramBot extends TelegramLongPollingBot {

    @Value("${telegram.token}")
    private String telegramToken;
    private StoreAiAgent storeAiAgent;

    public TelegramBot(StoreAiAgent storeAiAgent){
        this.storeAiAgent = storeAiAgent;
    }

    @PostConstruct
    public void registerTelegramBot(){
        try{
            TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
            api.registerBot(this);
        }
        catch (TelegramApiException ex){
            throw new RuntimeException(ex);
        }
    }


    @Override
    public void onUpdateReceived(Update request) {
        try{
            if(!request.hasMessage())
                return;
            String text = request.getMessage().getText();
            Long id = request.getMessage().getChatId();
            sendTyping(id);
            String botReply = storeAiAgent.chat(text);
            sendMessage(id, botReply);
        }catch (TelegramApiException ex){
            ex.printStackTrace();
        }
    }

    @Override
    public String getBotUsername() {
        return "EstoreBot";
    }

    @Override
    public String getBotToken() {
        return telegramToken;
    }

    @Override
    public void onRegister() {
        System.out.println("registered");
    }

    private void sendMessage(Long id, String message) throws TelegramApiException{
        SendMessage reply = new SendMessage(id.toString(),message);
        execute(reply);
    }

    private void sendTyping(Long chatId) throws TelegramApiException {
        SendChatAction sendChatAction = new SendChatAction();
        sendChatAction.setChatId(String.valueOf(chatId));
        sendChatAction.setAction(ActionType.TYPING);
        execute(sendChatAction);

    }
}
