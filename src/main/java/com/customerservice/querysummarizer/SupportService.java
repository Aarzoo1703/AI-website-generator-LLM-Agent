package com.customerservice.querysummarizer;
import com.customerservice.querysummarizer.aitools.CalculatorTool;
import com.customerservice.querysummarizer.aitools.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

@Service
public class SupportService {

    private final CalculatorTool calculatorTool;

    List<Message> history = new ArrayList<>();
    String SYSTEM_PROMPT = """
           You are a technical expert and reply to everything user asks you understanding the context properly.
           """;

    private final ChatClient chatClient;
    private final WeatherTool weatherTool;

    public SupportService(ChatClient.Builder builder,
                          CalculatorTool calculatorTool,
                          WeatherTool weatherTool)
    {
        this.chatClient = builder.build();
        this.calculatorTool = calculatorTool;
        this.weatherTool = weatherTool;
    }
    public Flux<String> chat(String message)
    {
        System.out.print("chat endpoint invoked...");

        StringBuilder fullResponse = new StringBuilder();
        history.add(new UserMessage(message));
        Flux<String> output = chatClient.prompt().system(SYSTEM_PROMPT).messages(history)
                .stream().content()
                .doOnNext(fullResponse :: append)
                .doOnComplete(() -> {history.add(new AssistantMessage(fullResponse.toString()));});
        return output;
    }
}
