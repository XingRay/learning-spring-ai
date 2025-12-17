package cn.nanosecond.learningspringai

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel
import org.junit.jupiter.api.Test
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.prompt.PromptTemplate
import org.springframework.ai.template.st.StTemplateRenderer
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.io.Resource

@SpringBootTest
class PromptTest(
    @Autowired
    private val dashScopeChatModel: DashScopeChatModel
) {

    @Test
    fun testSystemPrompt() {
        val chatClient = ChatClient.builder(dashScopeChatModel)
            .defaultSystem(
                """
                # 角色说明
                你是一名专业法律顾问A..
                
                ## 回复格式
                1. 问题分析
                2.相关依据
                3.梳理和建议
                
                **特别注意:**
                - 不承担律师责任。
                - 不生成涉敏、虚假内容。
            """.trimIndent()
            )
            .build()

        val response = chatClient.prompt().user("你好").call()
        println(response.content())
    }

    @Test
    fun testSystemPrompt2() {
        val chatClient = ChatClient.builder(dashScopeChatModel)
            .build()

        val response = chatClient.prompt()
            .system(
                """
                # 角色说明
                你是一名专业法律顾问A..
                
                ## 回复格式
                1. 问题分析
                2.相关依据
                3.梳理和建议
                
                **特别注意:**
                - 不承担律师责任。
                - 不生成涉敏、虚假内容。
            """.trimIndent()
            )
            .user("你好").call()
        println(response.content())
    }

    @Test
    fun testSystemPromptTemplate() {
        val chatClient = ChatClient.builder(dashScopeChatModel)
            .defaultSystem(
                """
                # 角色说明
                你是一名专业法律顾问
                
                ## 回复格式
                1. 问题分析
                2.相关依据
                3.梳理和建议
                
                **特别注意:**
                - 不承担律师责任。
                - 不生成涉敏、虚假内容。
                
                当前服务的用户：
                姓名：{name}，年龄：{age}，性别：{sex}
            """.trimIndent()
            )
            .build()

        val response = chatClient.prompt()
            .system { p ->
                p.param("name", "王小二")
                    .param("age", 20)
                    .param("sex", "男")
            }
            .user("你好")
            .call()
        println(response.content())
    }

    // 伪系统系提示词，不推荐使用
    @Test
    fun testSystemPromptTemplate2() {
        val chatClient = ChatClient.builder(dashScopeChatModel)
            .build()

        val response = chatClient.prompt()
            .user { p ->
                p.text(
                    """
                # 角色说明
                你是一名专业法律顾问
                
                ## 回复格式
                1. 问题分析
                2.相关依据
                3.梳理和建议
                
                **特别注意:**
                - 不承担律师责任。
                - 不生成涉敏、虚假内容。
                
                回答用户咨询的法律问题：
                {question}
            """.trimIndent()
                ).param("question", "我被裁员了，公司没有给补偿金，怎么办？")
            }
            .call()
        println(response.content())
    }

    @Test
    fun testPromptTemplateRender() {
        val promptTemplate = PromptTemplate.builder()
            .renderer(
                StTemplateRenderer.builder()
                    .startDelimiterToken('<')
                    .endDelimiterToken('>')
                    .build()
            )
            .template(
                """
                告诉我5部<composer>参演的电影。
            """.trimIndent()
            )
            .build()

        val prompt = promptTemplate.render(mapOf(Pair("composer", "John Williams")))
        println(prompt)
    }


    @Test
    fun testPromptTemplateFromResourceFile(
        @Value("classpath:/files/prompt.st")
        promptTemplate : Resource
    ) {
        val chatClient = ChatClient.builder(dashScopeChatModel)
            .defaultSystem(promptTemplate)
            .build()

        val response = chatClient.prompt()
            .system { p ->
                p.param("name", "王小二")
                    .param("age", 20)
                    .param("sex", "男")
            }
            .user("你好")
            .call()
        println(response.content())
    }
}