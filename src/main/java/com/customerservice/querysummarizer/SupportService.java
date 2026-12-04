package com.customerservice.querysummarizer;


import com.customerservice.querysummarizer.aitools.CalculatorTool;
import com.customerservice.querysummarizer.aitools.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SupportService {

    private final CalculatorTool calculatorTool;

    List<Message> history = new ArrayList<>();
    String SYSTEM_PROMPT = """
            You are an AI agent with access to external tools.
            1. For any arithmetic operations, ALWAYS use only calculator tool.
            2. For current weather details of any city, use Weather tool only.
            3. After receiving tool results, display answers naturally in 1 line.
           """;

    private final ChatClient chatClient;
    private final WeatherTool weatherTool;

    public SupportService(ChatClient.Builder builder, CalculatorTool calculatorTool, WeatherTool weatherTool)
    {
        this.chatClient = builder.build();
        this.calculatorTool = calculatorTool;
        this.weatherTool = weatherTool;
    }
    public String chat(String message)
    {
        history.add(new UserMessage(message));
        String output = chatClient.prompt().system(SYSTEM_PROMPT).tools(calculatorTool, weatherTool).messages(history).call().content();
        history.add(new AssistantMessage(output));
        return output;
    }
}
