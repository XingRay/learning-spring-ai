package cn.nanosecond.learningspringai.chatmemory

import org.junit.jupiter.api.Test
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor
import org.springframework.ai.chat.memory.MessageWindowChatMemory
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository
import org.springframework.ai.chat.model.ChatModel
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class JdbcChatMemoryTest(
    @Autowired
    @Qualifier("dashScopeChatModel")
    private val chatModel: ChatModel,

    @Autowired
    private val chatMemoryRepository: JdbcChatMemoryRepository
) {
    private val chatMemory = MessageWindowChatMemory.builder()
        .maxMessages(10)
        .chatMemoryRepository(chatMemoryRepository)
        .build()

    private val chatClient: ChatClient = ChatClient.builder(chatModel)
        .defaultAdvisors(PromptChatMemoryAdvisor.builder(chatMemory).build())
        .build()

    @Test
    fun testJdbcAdvisor() {
        println(chatClient.prompt().user("你好，我叫王小二").call().content())
        println(chatClient.prompt().user("你知道我是谁吗？").call().content())
    }
}