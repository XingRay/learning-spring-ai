package cn.nanosecond.learningspringai.ai.configuration

import cn.nanosecond.learningspringai.configuration.RedisServerConfig
import com.alibaba.cloud.ai.memory.redis.JedisRedisChatMemoryRepository
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.ai.chat.memory.MessageWindowChatMemory
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ChatMemoryConfiguration {

    @Bean
    fun jedisRedisChatMemoryRepository(
        redisServerConfig: RedisServerConfig
    ): JedisRedisChatMemoryRepository {
        return JedisRedisChatMemoryRepository.builder()
            .host(redisServerConfig.host)
            .port(redisServerConfig.port)
            .username(redisServerConfig.username)
            .password(redisServerConfig.password)
            .build()
    }

    @Bean
    fun chatMemory(
        repository: JedisRedisChatMemoryRepository
    ): ChatMemory {
        return MessageWindowChatMemory.builder()
            .maxMessages(10)
            .chatMemoryRepository(repository)
            .build()
    }
}