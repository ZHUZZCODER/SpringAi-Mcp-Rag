package org.zhu.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.zhu.bean.ChatEntity;
import org.zhu.service.ChatService;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/test")
    public String test(){
        return chatService.chatTest("你是谁");
    }

    @GetMapping("/chatResponse")
    public Flux<ChatResponse> chatResponse(@RequestParam("message") String message) {
        return chatService.streamResponse(message);
    }

    @GetMapping("/chatString")
    public Flux<String> chatString(String message, HttpServletResponse response){
        response.setCharacterEncoding("UTF-8");
        return chatService.streamString(message);
    }

    @PostMapping("/doChat")
    public void doChat(@RequestBody ChatEntity chatEntity) {
        chatService.doChat(chatEntity);
    }
}
