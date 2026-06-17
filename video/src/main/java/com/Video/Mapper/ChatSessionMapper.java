package com.Video.Mapper;

import com.Video.Entity.ChatSession;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChatSessionMapper {


    public void  save(ChatSession chatSession);

}
