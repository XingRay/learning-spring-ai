package cn.nanosecond.learningspringai.model

import com.google.genai.Client
import com.google.genai.types.GenerateContentConfig
import org.junit.jupiter.api.Test
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.ai.google.genai.GoogleGenAiChatModel
import org.springframework.ai.google.genai.GoogleGenAiChatOptions
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class GoogleModelTest(
    @Autowired
    @Qualifier("googleGenAiChatModel")
    private val googleGenAiChatModel: GoogleGenAiChatModel,

    @Autowired
    private val genAiClient: Client,
) {

    @Test
    fun testGoogleModel() {
        val options = GoogleGenAiChatOptions.builder()
            .model("gemini-3-pro-image-preview")
            .build()
        val message = googleGenAiChatModel.call(Prompt("你是谁？给我讲一个简单的小故事", options)).result.output.text
        println(message)
    }

    @Test
    fun testGoogleModelStream() {
        val options = GoogleGenAiChatOptions.builder()
            .model("gemini-3-pro-image-preview")
            .build()
        googleGenAiChatModel.stream(Prompt("你是谁？给我讲一个简单的小故事", options)).toIterable().forEach {
            println("==> ${it.result.output.text}")
        }
    }

    @Test
    fun testGenAiClientStream() {
        val modelName = GoogleGenAiChatModel.ChatModel.GEMINI_3_PRO_PREVIEW.value
        val config = GenerateContentConfig.builder()

            .build()
        genAiClient.models.generateContentStream(modelName, "你是谁？给我讲一个简单的小故事", config).forEach {
            println("==> ${it.text()}")
        }
    }
}