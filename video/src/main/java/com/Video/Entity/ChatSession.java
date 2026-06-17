package com.Video.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class ChatSession implements Serializable {
    private Long id ;
    private String sessionId ;
    private Long userId;
    private String title;
    private LocalDateTime createTime;
    private LocalDateTime updateTime ;
    private Long creater;
    private Long updater;

}
