package com.Video.Service;

import com.Video.VO.HotVO;
import com.Video.VO.MessageVO;
import com.Video.VO.SessionVO;

import java.util.ArrayList;
import java.util.List;

public interface sessionService {

    public SessionVO createSession(Integer questionNum);


    ArrayList<HotVO> getHot(Integer questionNum);


    /**
     * 根据会话id查询消息列表
     *
     * @param sessionId 会话id
     * @return 消息列表
     */
    List<MessageVO> queryBySessionId(String sessionId);

}
