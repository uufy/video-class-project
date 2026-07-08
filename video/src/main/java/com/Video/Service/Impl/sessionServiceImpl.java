package com.Video.Service.Impl;

import cn.hutool.core.stream.StreamUtil;
import com.Video.Entity.ChatSession;
import com.Video.Enums.MessageTypeEnum;
import com.Video.Mapper.ChatSessionMapper;
import com.Video.Service.ChatService;
import com.Video.Service.sessionService;
import com.Video.VO.HotVO;
import com.Video.VO.MessageVO;
import com.Video.VO.SessionVO;
import com.Video.config.SessionProperties;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.MessageType;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
public class sessionServiceImpl implements sessionService {

    @Autowired
    private SessionProperties sessionProperties;

    @Autowired
    private ChatSessionMapper chatSessionMapper;
    private final ChatMemory chatMemory;

    public sessionServiceImpl(ChatMemory chatMemory) {
        this.chatMemory = chatMemory;
    }

    @Override
    public SessionVO createSession(Integer questionNum) {

        SessionVO sessionVO = new SessionVO();


        System.out.println(sessionProperties.getTitle()+sessionProperties.getDescribe()+sessionProperties.getExamples());
        BeanUtils.copyProperties(sessionProperties,sessionVO);
        System.out.println(sessionVO.getExamples()+sessionVO.getDescribe());
        Collections.shuffle(sessionVO.getExamples());

        sessionVO.setExamples(new ArrayList<>(sessionVO.getExamples().subList(0,questionNum)));
        sessionVO.setSessionId(UUID.randomUUID().toString());

        ChatSession chatSession = new ChatSession();

        chatSession.setSessionId(sessionVO.getSessionId());
        chatSession.setUserId(1L);//当前用户id
        chatSession.setCreateTime(LocalDateTime.now());
        chatSession.setUpdateTime(LocalDateTime.now());
        chatSession.setCreater(1L);
        chatSession.setUpdater(1L);

        //TODO 存入数据库


        return sessionVO;
    }

    @Override
    public ArrayList<HotVO> getHot(Integer questionNum) {

        List<HotVO> hotVOS = sessionProperties.getExamples().subList(0, questionNum);
        ArrayList<HotVO> list = new ArrayList<>(hotVOS);
        return list;
    }

    @Override
    public List<MessageVO> queryBySessionId(String sessionId) {
        // 根据会话ID获取对话ID
        String conversationId = ChatService.getConversationId(sessionId);
        // 从Redis中获取历史消息
        List<Message> messageList = this.chatMemory.get(conversationId);
        // 过滤并转换消息列表
        return StreamUtil.of(messageList)
                // 过滤掉非用户消息和助手消息
                .filter(message -> message.getMessageType() == MessageType.ASSISTANT || message.getMessageType() == MessageType.USER)
                // 转换为MessageVO对象
                .map(message -> MessageVO.builder()
                        .content(message.getText())
                        .type(MessageTypeEnum.valueOf(message.getMessageType().name()))
                        .build())
                .toList();
    }
}
