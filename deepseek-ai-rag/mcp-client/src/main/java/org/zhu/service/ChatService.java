package org.zhu.service;

import org.springframework.ai.chat.model.ChatResponse;
import org.zhu.bean.ChatEntity;
import reactor.core.publisher.Flux;

public interface ChatService {

    /**
     * 测试大模型
     * @param message
     * @return
     */
    public String chatTest(String message);

    /**
     * 测试大模型流式返回
     * @param message
     * @return
     */
    public Flux<ChatResponse> streamResponse(String message);

    /**
     * 大模型流式返回
     * @param message
     * @return
     */
    public Flux<String> streamString(String message);

    public void doChat(ChatEntity chatEntity);
}
