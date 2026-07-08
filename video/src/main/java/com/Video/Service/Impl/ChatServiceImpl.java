package com.Video.Service.Impl;

import com.Video.Enums.ChatEventTypeEnum;
import com.Video.Service.ChatService;
import com.Video.VO.ChatEventVO;
import com.Video.config.SystemPromptConfig;
import org.apache.catalina.User;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;


@Service
public class ChatServiceImpl implements ChatService {

    @Autowired
    private SystemPromptConfig systemPromptConfig;

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private RedisTemplate redisTemplate;


    @Override
    public Flux<ChatEventVO> chat(String sessionId, String question) {
        String conversationId = ChatService.getConversationId(sessionId);
        return chatClient.prompt()
                .system(promptSystem -> promptSystem
                        .text(systemPromptConfig.getChatSystemMessage().get())
                        .params(Map.of("now", LocalDateTime.now()))
                )
                .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID,conversationId))//设置对话记忆中的对话id
                .user(question)
                .stream()
                .chatResponse()
                .doFirst(()->redisTemplate.opsForValue().setIfAbsent(sessionId, Boolean.TRUE,30, TimeUnit.SECONDS))
                .doOnError(throwable -> redisTemplate.opsForValue().setIfAbsent(sessionId,Boolean.FALSE,2, TimeUnit.SECONDS))
//                .doOnComplete(()-> redisTemplate.opsForValue().setIfAbsent(sessionId,Boolean.FALSE,2, TimeUnit.SECONDS))
                .takeWhile(response -> Boolean.TRUE.equals(redisTemplate.opsForValue().get(sessionId)))
                .map(chatresponse ->{
                    String text= chatresponse.getResult().getOutput().getText();
                    return ChatEventVO.builder()
                            .eventData(text)
                            .eventType(ChatEventTypeEnum.DATA.getValue())
                            .build();
                })
                .concatWith(Flux.just(ChatEventVO.builder()
                        .eventType(ChatEventTypeEnum.STOP.getValue())
                        .build()));
    }

    @Override
    public void stop(String sessionId) {
        redisTemplate.opsForValue().setIfAbsent(sessionId,Boolean.FALSE,10, TimeUnit.SECONDS);
    }
}
