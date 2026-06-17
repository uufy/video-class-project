package com.Video.config;

import com.Video.VO.HotVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
@ConfigurationProperties(prefix = "video.session")
public class SessionProperties {

    private String title="默认标题";
    private String describe="默认描述";
    private List<HotVO> examples = new ArrayList<>();

}
