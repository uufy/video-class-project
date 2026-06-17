package com.Video.Service;

import com.Video.VO.ChatEventVO;
import reactor.core.publisher.Flux;

public interface ChatService {


    public Flux<ChatEventVO> chat(String sessionId, String question);

    void stop(String sessionId);
}
