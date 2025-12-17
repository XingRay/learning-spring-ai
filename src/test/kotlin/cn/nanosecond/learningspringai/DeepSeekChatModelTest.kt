package cn.nanosecond.learningspringai

import org.junit.jupiter.api.Test
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.ai.deepseek.DeepSeekAssistantMessage
import org.springframework.ai.deepseek.DeepSeekChatModel
import org.springframework.ai.deepseek.DeepSeekChatOptions
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class DeepSeekChatModelTest(
    @Autowired
    private val chatModel: DeepSeekChatModel
) {

    @Test
    fun testChatModel() {
        println(chatModel.call("你好，你是谁？"))
    }

    @Test
    fun testChatModelStream() {
        val flux = chatModel.stream("你好，你是谁？")
        flux.toIterable().forEach { println(it) }
    }

    @Test
    fun testModelOptions() {
        val options = DeepSeekChatOptions.builder()
            .model("deepseek-reasoner")
            .temperature(1.9)
            .build()
        val prompt = Prompt("写一句诗描述清晨", options)
        val response = chatModel.call(prompt)
        println(response.result.output.text)
    }

    @Test
    fun testModelOptionsStream() {
        val options = DeepSeekChatOptions.builder()
            .model("deepseek-reasoner")
            .temperature(1.9)
            .build()
        val prompt = Prompt("写一句诗描述清晨", options)
        val response = chatModel.stream(prompt)
        response.toIterable().forEach { println(it) }
    }

    @Test
    fun testReasoning() {
        val options = DeepSeekChatOptions.builder()
            .model("deepseek-reasoner")
            .build()
        val prompt = Prompt("你好，你是谁？", options)
        val response = chatModel.call(prompt)

        val message = response.result.output
        if (message is DeepSeekAssistantMessage) {
            println(message.reasoningContent)
        }
        println("=============================")
        println(response.result.output.text)
    }
}