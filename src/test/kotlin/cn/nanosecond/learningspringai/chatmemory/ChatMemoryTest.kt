package cn.nanosecond.learningspringai.chatmemory

import org.junit.jupiter.api.Test
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.ai.chat.memory.ChatMemoryRepository
import org.springframework.ai.chat.memory.MessageWindowChatMemory
import org.springframework.ai.chat.model.ChatModel
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean


@SpringBootTest
class ChatMemoryTest(
    @Autowired
    @Qualifier("dashScopeChatModel")
    private val chatModel: ChatModel,

    @Autowired
    private val chatMemory: ChatMemory
) {

    @TestConfiguration
    class TestConfig {
        @Bean
        fun testChatMemory(chatMemoryRepository: ChatMemoryRepository): ChatMemory {
            return MessageWindowChatMemory
                .builder()
                .maxMessages(10)
                .chatMemoryRepository(chatMemoryRepository).build()
        }
    }

    private val chatClient: ChatClient = ChatClient.builder(chatModel)
        .build()

    private val chatClient2: ChatClient = ChatClient.builder(chatModel)
        .defaultAdvisors(PromptChatMemoryAdvisor.builder(chatMemory).build())
        .build()

    @Test
    fun testLostChatMemory() {
        println(chatClient.prompt().user("你好，我叫王小二").call().content())
        println(chatClient.prompt().user("你知道我是谁吗？").call().content())
    }

    @Test
    fun testChatMemory() {
        println(chatClient2.prompt().user("你好，我叫王小二").call().content())
        println(chatClient2.prompt().user("你知道我是谁吗？").call().content())
    }

    @Test
    fun testChatMemory2(
        @Qualifier("testChatMemory")
        @Autowired testChatMemory: ChatMemory
    ) {
        val chatClient = ChatClient.builder(chatModel)
            .defaultAdvisors(SimpleLoggerAdvisor(), PromptChatMemoryAdvisor.builder(testChatMemory).build())
            .build()

        println(chatClient.prompt().user("你好，我叫王小二").call().content())
        println(chatClient.prompt().user("你知道我是谁吗？").call().content())
    }

    @Test
    fun testChatMemory3(
        @Qualifier("testChatMemory")
        @Autowired testChatMemory: ChatMemory
    ) {
        val chatClient = ChatClient.builder(chatModel)
            .defaultAdvisors(PromptChatMemoryAdvisor.builder(testChatMemory).build())
            .build()

        println(chatClient.prompt().user("你好，我叫王小二").advisors { advisorSpec ->
            advisorSpec.param(ChatMemory.CONVERSATION_ID, "1")
        }.call().content())

        println(chatClient.prompt().user("你知道我是谁吗？").advisors { advisorSpec ->
            advisorSpec.param(ChatMemory.CONVERSATION_ID, "1")
        }.call().content())

        println(chatClient.prompt().user("你知道我是谁吗？").advisors { advisorSpec ->
            advisorSpec.param(ChatMemory.CONVERSATION_ID, "2")
        }.call().content())
    }
}