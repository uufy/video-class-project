package com.Video.Service;

import com.Video.VO.ChatEventVO;
import reactor.core.publisher.Flux;

public interface ChatService {

    static String getConversationId(String sessionId){
        return 1+"_"+sessionId;
    }


    public Flux<ChatEventVO> chat(String sessionId, String question);

    void stop(String sessionId);
}
