package cn.nanosecond.mcpserver

import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.ai.tool.method.MethodToolCallbackProvider
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class UserToolConfiguration {

    @Bean
    fun toolCallbackProvider(
        userToolService: UserToolService
    ): ToolCallbackProvider {
        return MethodToolCallbackProvider.builder().toolObjects(userToolService).build()
    }
}