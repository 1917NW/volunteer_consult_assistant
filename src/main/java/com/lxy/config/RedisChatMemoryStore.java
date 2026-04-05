package com.lxy.config;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import jakarta.annotation.Resource;
import org.redisson.Redisson;
import org.redisson.api.RBucket;
import org.redisson.api.RList;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Repository
public class RedisChatMemoryStore implements ChatMemoryStore {

    @Resource
    private Redisson redisson;

    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        RBucket<String> bucket = redisson.getBucket(memoryId.toString());
        String jsonStr = bucket.get();
        return ChatMessageDeserializer.messagesFromJson(jsonStr);
    }

    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> list) {
        // redisson更新list
        RBucket<String> bucket = redisson.getBucket(memoryId.toString());
        String s = ChatMessageSerializer.messagesToJson(list);
        bucket.set(s, Duration.ofDays(1));
    }

    @Override
    public void deleteMessages(Object memoryId) {
        redisson.getKeys().delete(memoryId.toString());
    }
}
