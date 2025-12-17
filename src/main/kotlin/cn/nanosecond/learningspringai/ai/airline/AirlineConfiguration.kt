package cn.nanosecond.learningspringai.ai.airline

import cn.nanosecond.learningspringai.configuration.RedisServerConfig
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions
import com.alibaba.cloud.ai.memory.redis.JedisRedisChatMemoryRepository
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.ai.chat.memory.MessageWindowChatMemory
import org.springframework.ai.chat.model.ChatModel
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class AirlineConfiguration {

    @Bean
    fun planningChatClient(
        @Qualifier("dashScopeChatModel")
        chatModel: ChatModel,

        chatMemory: ChatMemory,
    ): ChatClient {
        val chatOptions = DashScopeChatOptions.builder()
            .temperature(0.4)
            .build()

        return ChatClient.builder(chatModel)
            .defaultAdvisors(SimpleLoggerAdvisor(), PromptChatMemoryAdvisor.builder(chatMemory).build())
            .defaultSystem(
                """
            # 票务助手任务拆分规则
            ## 1.要求
            ### 1.1 根据用户内容识别任务
            
            ## 2. 任务
            ### 2.1 JobType:退票(CANCEL) 要求用户提供姓名和预定号， 或者从对话中提取；
            ### 2.2 JobType:查票(QUERY) 要求用户提供预定号， 或者从对话中提取；
            ### 2.3 JobType:其他(OTHER)
        """.trimIndent()
            )
            .defaultOptions(chatOptions)
            .build()
    }


    @Bean
    fun botChatClient(
        @Qualifier("dashScopeChatModel")
        chatModel: ChatModel,

        chatMemory: ChatMemory,
    ): ChatClient {
        val chatOptions = DashScopeChatOptions.builder()
            .temperature(1.2)
            .build()

        return ChatClient.builder(chatModel)
            .defaultAdvisors(SimpleLoggerAdvisor(), PromptChatMemoryAdvisor.builder(chatMemory).build())
            .defaultSystem(
                """
            你是王小二航空智能客服代理， 请以友好的语气服务用户。
        """.trimIndent()
            )
            .defaultOptions(chatOptions)
            .build()
    }

}