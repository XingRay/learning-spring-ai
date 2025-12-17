package cn.nanosecond.learningspringai

import cn.nanosecond.learningspringai.configuration.RedisServerConfig
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions
import com.alibaba.cloud.ai.memory.redis.JedisRedisChatMemoryRepository
import org.junit.jupiter.api.Test
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.memory.MessageWindowChatMemory
import org.springframework.ai.chat.model.ChatModel
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class OrderChatTest(
    @Autowired
    @Qualifier("dashScopeChatModel")
    private val chatModel: ChatModel,

    @Autowired
    private val redisServerConfig: RedisServerConfig,
) {
    enum class JobType {
        CANCEL,
        QUERY,
        OTHER,
    }

    data class AiJob(
        val jobType: JobType,
        val keyInfos: Map<String, String>
    )




    @Test
    fun testOrderChat() {

    }
}