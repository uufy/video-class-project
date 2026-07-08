package com.Video.Controller;


import com.Video.Service.sessionService;
import com.Video.VO.MessageVO;
import com.Video.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("ais/session")
public class sessionController {

    @Autowired
    private sessionService sessionService;

    @PostMapping("/hello")
    public Result createSession(@RequestParam(value = "n",defaultValue = "3") Integer questionNum) {



        return Result.success(sessionService.createSession(questionNum));
    }


    @GetMapping("/hot")
    public Result hot(@RequestParam(value = "n",defaultValue = "3") Integer questionNum) {


        return Result.success(sessionService.getHot(questionNum));
    }


    /**
     * 查询单个历史对话详情
     *
     * @return 对话记录列表
     */
    @GetMapping("/{sessionId}")
    public List<MessageVO> queryBySessionId(@PathVariable("sessionId") String sessionId) {
        return this.sessionService.queryBySessionId(sessionId);
    }


}
