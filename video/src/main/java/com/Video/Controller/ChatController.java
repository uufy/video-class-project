package com.Video.Controller;


import com.Video.DTO.ChatDTO;
import com.Video.Service.ChatService;
import com.Video.VO.ChatEventVO;
import com.Video.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("ais/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping(produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ChatEventVO> chat(@RequestBody ChatDTO chatDTO){


        return chatService.chat(chatDTO.getSessionId(),chatDTO.getQuestion());

    }
    @PostMapping("stop")
    public Result stop(@RequestParam String sessionId){
        chatService.stop(sessionId);
        return Result.success();
    }



}
