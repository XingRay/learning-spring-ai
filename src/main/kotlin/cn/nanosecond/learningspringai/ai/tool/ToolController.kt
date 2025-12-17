package cn.nanosecond.learningspringai.ai.tool

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(path = ["/api/ai/tool"])
class ToolController(
//    @Qualifier("toolChatClient")
    private val toolChatClient: ChatClient,
    private val toolService: ToolService,
) {

    @GetMapping("/chat")
    fun chat(
        @RequestParam(value = "message", defaultValue = "讲个笑话")
        message: String
    ): String {
        return toolChatClient.prompt()
            .advisors { spec ->
                spec.param(ChatMemory.CONVERSATION_ID, "30")
            }
            .user(message)
            .toolCallbacks(toolService.getToolCallbackList())
            .call().content() ?: ""
    }
}