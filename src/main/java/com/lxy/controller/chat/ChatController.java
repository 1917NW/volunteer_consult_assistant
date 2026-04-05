package com.lxy.controller.chat;


import com.lxy.aiservice.ConsultantService;
import jakarta.annotation.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@CrossOrigin
public class ChatController {

    @Resource
    private ConsultantService consultantService;

    @RequestMapping("/chat")
    public String chat(@RequestParam("userMessage") String userMessage) {
        return consultantService.chat(userMessage);
    }

    @RequestMapping(value = "/chatStream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chatStream(@RequestParam("memoryId") String memoryId, @RequestParam("userMessage") String userMessage) {
        return consultantService.chatStream(memoryId, userMessage);
    }

    @RequestMapping(value = "/translate", produces = "text/html;charset=utf-8")
    public Flux<String> translate(@RequestParam("userMessage") String userMessage) {return consultantService.englishTeacher(userMessage);}




}
