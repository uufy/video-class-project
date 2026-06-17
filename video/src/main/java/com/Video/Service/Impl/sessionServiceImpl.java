package com.Video.Service.Impl;

import com.Video.Entity.ChatSession;
import com.Video.Mapper.ChatSessionMapper;
import com.Video.Service.sessionService;
import com.Video.VO.HotVO;
import com.Video.VO.SessionVO;
import com.Video.config.SessionProperties;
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
}
