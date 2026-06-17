package com.Video.VO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionVO {


    private String sessionId;

    private String title;

    private String describe;

    private List<HotVO> examples;

}
