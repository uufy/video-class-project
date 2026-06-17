package com.Video.Service;

import com.Video.VO.HotVO;
import com.Video.VO.SessionVO;

import java.util.ArrayList;

public interface sessionService {

    public SessionVO createSession(Integer questionNum);


    ArrayList<HotVO> getHot(Integer questionNum);

}
