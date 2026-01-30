package org.zhu.service.impl;

import cn.hutool.json.JSONUtil;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.zhu.bean.ChatEntity;
import org.zhu.bean.ChatResponseEntity;
import org.zhu.enums.SSEMsgType;
import org.zhu.service.ChatService;
import org.zhu.utils.SSEServer;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements ChatService {

    private  final ChatClient chatClient;


    public  ChatServiceImpl(ChatClient.Builder chatClientBuilder, ToolCallbackProvider mcpTools) {
        this.chatClient = chatClientBuilder
                .defaultToolCallbacks(mcpTools)
                .build();
    }

    @Override
    public String chatTest(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @Override
    public Flux<ChatResponse> streamResponse(String message) {
        Flux<ChatResponse> output = chatClient.prompt()
                .user(message)
                .stream()
                .chatResponse();
        return output;
    }

    @Override
    public Flux<String> streamString(String message) {
        return chatClient.prompt()
                .user(message)
                .stream()
                .content();
    }

    @Override
    public void doChat(ChatEntity chatEntity) {
        String userId = chatEntity.getCurrentUserName();
        String prompt = chatEntity.getMessage();
        String botMsgId = chatEntity.getBotMsgId();
        Flux<String> stringFlux = chatClient.prompt()
                .user(prompt)
                .stream()
                .content();
        List<String> list = stringFlux.toStream().map(chatResponse->{
            String content = chatResponse.toString();
            SSEServer.sendMsg(userId,content, SSEMsgType.add);
            return content;
        }).collect(Collectors.toList());
        // 拼接历史消息
        String fullContent = list.stream().collect(Collectors.joining());
        // 封装成传递给前端格式
        ChatResponseEntity chatResponseEntity = new ChatResponseEntity(fullContent,botMsgId);
        SSEServer.sendMsg(userId, JSONUtil.toJsonStr(chatResponseEntity), SSEMsgType.finish);
    }
}
