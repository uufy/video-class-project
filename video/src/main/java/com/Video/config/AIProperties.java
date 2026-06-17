package com.Video.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Configuration
@ConfigurationProperties(prefix = "video.ai.prompt")
public class AIProperties {

    private System system;

    @Data
    public static class System{

        private Chat chat;

        @Data
        public static class Chat{
            private String dataId;
            private String group="DEFAULT_GROUP";
            private long timeoutMs=20000L;
        }


    }





}
