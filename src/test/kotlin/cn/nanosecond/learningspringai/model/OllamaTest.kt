package cn.nanosecond.learningspringai.model

import org.junit.jupiter.api.Test
import org.springframework.ai.chat.messages.UserMessage
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.ai.content.Media
import org.springframework.ai.ollama.OllamaChatModel
import org.springframework.ai.ollama.api.OllamaChatOptions
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.io.FileSystemResource
import org.springframework.util.MimeTypeUtils

@SpringBootTest
class OllamaTest(
    @Autowired val chatModel: OllamaChatModel
) {

    @Test
    fun chatTest() {
        println(chatModel.call("你是谁？"))
    }

    @Test
    fun chatNoThinkTest() {
        val options = OllamaChatOptions.builder()
            .disableThinking()
            .build()
        println(chatModel.call(Prompt("你是谁？", options)))
    }

    @Test
    fun testMultiModality() {
        val resource = FileSystemResource("E:\\resources\\images\\icon.jpg")
        val media = Media(MimeTypeUtils.IMAGE_JPEG, resource)

        val options = OllamaChatOptions.builder()
            .model("gemma3")
            .build()

        val response = chatModel.call(
            Prompt(
                UserMessage.builder()
                    .media(media)
                    .text("识别图片")
                    .build(),
                options
            )
        )

        println(response.result.output.text)
    }
}