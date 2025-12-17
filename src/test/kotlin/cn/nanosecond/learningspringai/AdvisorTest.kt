package cn.nanosecond.learningspringai

import cn.nanosecond.learningspringai.ai.advisor.ReReadingAdvisor
import org.junit.jupiter.api.Test
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.model.ChatModel
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class AdvisorTest(
    @Autowired
    @Qualifier("dashScopeChatModel")
    private val chatModel: ChatModel
) {

    private val chatClient: ChatClient = ChatClient.builder(chatModel)
        .defaultAdvisors(SimpleLoggerAdvisor(), SafeGuardAdvisor(listOf("张三", "王小二"), "无法响应", 0))
        .build()

    @Test
    fun testLogAdvisor() {
        println(chatClient.prompt().user("你好，你是谁？").call().content())
    }

    @Test
    fun testSafeGuardAdvisor() {
        println(chatClient.prompt().user("王小二是谁？").call().content())
    }

    @Test
    fun testReReadingAdvisor() {
        println(chatClient.prompt().advisors(ReReadingAdvisor()).user("食盐的主要成分？").call().content())
    }
}