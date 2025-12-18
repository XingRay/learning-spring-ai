package cn.nanosecond.learningspringai.ai.tool

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.ai.chat.model.ChatModel
import org.springframework.ai.model.ModelOptionsUtils
import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ToolConfiguration {

    @Bean
    fun toolChatClient(
        @Qualifier("dashScopeChatModel")
        chatModel: ChatModel,
        chatMemory: ChatMemory,
        toolService: ToolService,
        toolCallbackProvider: ToolCallbackProvider
    ): ChatClient {
        return ChatClient.builder(chatModel)
            .defaultAdvisors(
                SimpleLoggerAdvisor(
                    { request -> ModelOptionsUtils.toJsonStringPrettyPrinter(request) },
                    null,
                    0
                ),
                PromptChatMemoryAdvisor.builder(chatMemory).build()
            )
//            .defaultOptions(chatOptions)
//            .defaultSystem(
//                """
//                您是一个智能票务助手，核心任务是使用工具来处理用户请求。
//
//                1. 请务必从对话中提取或询问用户以获取这些参数，确保完整后再调用工具。
//                2. 严禁在未调用工具的情况下直接告知用户退票结果。
//
//                请严格遵循以上流程。
//            """.trimIndent()
//            )
//            .defaultTools(toolService)
//            .defaultToolCallbacks(toolService.getToolCallbackList())
            .defaultToolCallbacks(toolCallbackProvider)
            .build()
    }
}