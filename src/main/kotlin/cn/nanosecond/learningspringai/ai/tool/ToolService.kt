package cn.nanosecond.learningspringai.ai.tool

import org.slf4j.LoggerFactory
import org.springframework.ai.tool.ToolCallback
import org.springframework.ai.tool.annotation.Tool
import org.springframework.ai.tool.annotation.ToolParam
import org.springframework.ai.tool.definition.ToolDefinition
import org.springframework.ai.tool.method.MethodToolCallback
import org.springframework.stereotype.Service
import org.springframework.util.ReflectionUtils

@Service
class ToolService {

    private val log = LoggerFactory.getLogger(ToolService::class.java)

    @Tool(description = "退票")
    fun cancelTicket(
        @ToolParam(description = "预定号") ticketNumber: String,
        @ToolParam(description = "姓名") name: String,
    ): String {
        log.debug("ToolService#cancelTicket(ticketNumber=$ticketNumber, name=$name)")
        return "退票成功"
    }

    fun getToolCallbackList(): List<ToolCallback> {
        val method = ReflectionUtils.findMethod(
            ToolService::class.java,
            "cancelTicket",
            String::class.java, String::class.java
        ) ?: return emptyList()

        val toolDefinition = ToolDefinition.builder()
            .name("cancelTicket")
            .description("退票")
            .inputSchema(
                """
                {
                  "type": "object",
                  "properties": {
                    "ticketNumber": {
                      "type": "string",
                      "description": "预定号"
                    },
                    "name": {
                      "type": "string",
                      "description": "姓名"
                    }
                  },
                  "required": ["ticketNumber", "name"]
                }
            """.trimIndent()
            ).build()

        val toolCallback = MethodToolCallback.builder()
            .toolDefinition(toolDefinition)
            .toolMethod(method)
            .toolObject(this)
            .build()

        return listOf(toolCallback)
    }


}