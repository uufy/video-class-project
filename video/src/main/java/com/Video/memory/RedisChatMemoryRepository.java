package com.Video.memory;

import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.stream.StreamUtil;
import org.apache.el.stream.Stream;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.messages.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.amqp.RabbitProperties;
import org.springframework.data.redis.core.BoundListOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


public class RedisChatMemoryRepository implements ChatMemoryRepository {

    @Autowired
    private RedisTemplate<String,Object> redisTemplate;

    private static final String DEFAULT_PREFIX="CHAT:";

    private final String prefix;

    public RedisChatMemoryRepository(){
        this.prefix=DEFAULT_PREFIX;
    }

    public RedisChatMemoryRepository(String prefix){
        this.prefix=prefix;
    }




    @Override
    public List<String> findConversationIds() {
        List<String> keys= (List<String>) redisTemplate.keys(this.prefix + "*")
                .stream()
                .map(obj -> {
                    String s = String.valueOf(obj);
                    return s.startsWith(this.prefix)
                            ? "" + s.substring(this.prefix.length())
                            : obj; // 不匹配则保留原始Object，避免意外类型转换
                })
                .collect(Collectors.toList());


        return keys;
    }

    @Override
    public List<Message> findByConversationId(String conversationId) {

        String key = this.getKey(conversationId);
        BoundListOperations listOps = redisTemplate.boundListOps(key);

        List<String> messages = listOps.range(0, -1);

        return CollStreamUtil.toList(messages,MessageUtil::toMessage);
    }

    @Override
    public void saveAll(String conversationId, List<Message> messages) {
        //message是包含所有对话的列表
        String key = this.getKey(conversationId);
        BoundListOperations listOps = redisTemplate.boundListOps(key);
        //将消息保存时，需要将原有消息删除，不然会重复
        this.deleteByConversationId(conversationId);


        messages.forEach(messsage -> listOps.rightPush(MessageUtil.toJson(messsage)));

    }

    @Override
    public void deleteByConversationId(String conversationId) {
        String key= this.prefix+conversationId;
        redisTemplate.delete(key);
    }


    public String getKey(String conversationId){
        return this.prefix+conversationId;
    }

}
