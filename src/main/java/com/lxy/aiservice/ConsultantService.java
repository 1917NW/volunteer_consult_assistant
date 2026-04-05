package com.lxy.aiservice;


import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT, chatModel = "openAiChatModel",
        streamingChatModel = "openAiStreamingChatModel",
        chatMemoryProvider = "chatMemoryProvider",
        contentRetriever = "volunteerContentRetriever",
        tools = "reservationTool")
public interface ConsultantService {
    public String chat(String message);

    @SystemMessage(fromResource = "/system_prompt/volunteer.txt")
    public Flux<String> chatStream(@MemoryId String memoryId, @UserMessage String message);

    @UserMessage(value = "你是一名英语老师，请将用户问题翻译为英文。{{it}}")
    public Flux<String> englishTeacher(String message);
}
