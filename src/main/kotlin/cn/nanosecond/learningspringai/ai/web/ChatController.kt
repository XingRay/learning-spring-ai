package cn.nanosecond.learningspringai.ai.web

import cn.nanosecond.learningspringai.ai.service.AiPlatform
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.deepseek.DeepSeekChatModel
import org.springframework.ai.ollama.OllamaChatModel
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Flux


@RestController
@RequestMapping("/api/ai")
class ChatController(
    private val deepSeekChatModel: DeepSeekChatModel,
    private val ollamaChatModel: OllamaChatModel,
    private val dashScopeChatModel: DashScopeChatModel,
) {

    private val models = mapOf(
        Pair(AiPlatform.DEEPSEEK, deepSeekChatModel),
        Pair(AiPlatform.OLLAMA, ollamaChatModel),
        Pair(AiPlatform.DASH_SCOPE, dashScopeChatModel)
    )

    @PostMapping(value = ["/chat"], produces = ["text/stream;charset=UTF8"])
    fun chat(@RequestBody chatRequest: ChatRequest): String {
        val chatModel = models[chatRequest.modelOption.platform]
        if (chatModel == null) {
            return ""
        }
        val chatClient = ChatClient.builder(chatModel)
            .build()
        val response = chatClient.prompt().user(chatRequest.message).call()
        return response.content() ?: ""
    }

    @PostMapping(value = ["/chat-stream"], produces = ["text/stream;charset=UTF8"])
    fun chatStream(@RequestBody chatRequest: ChatRequest): Flux<String> {
        val chatModel = models[chatRequest.modelOption.platform]
        if (chatModel == null) {
            return Flux.empty()
        }
        val chatClient = ChatClient.builder(chatModel)
            .build()
        return chatClient.prompt().user(chatRequest.message).stream().content()
    }
}