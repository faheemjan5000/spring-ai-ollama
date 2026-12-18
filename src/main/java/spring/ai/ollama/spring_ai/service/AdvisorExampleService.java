package spring.ai.ollama.spring_ai.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class AdvisorExampleService {

    private final ChatClient chatClient;

    public AdvisorExampleService(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }

    public String getAnswer(String message) {

        log.info("AdvisorExampleService.getAnswer called with message: {}", message);
        log.info("Calling AI.....");

        String response = chatClient.prompt()
                .advisors(List.of(new SimpleLoggerAdvisor() , new SafeGuardAdvisor(List.of("violence", "hate","password"))))
                .user(message)
                .call()
                .content();

        log.info("response from AI {}",response);

        return response;
    }

}
