package cn.nanosecond.learningspringai.ai.advisor

import org.springframework.ai.chat.client.ChatClientRequest
import org.springframework.ai.chat.client.ChatClientResponse
import org.springframework.ai.chat.client.advisor.api.AdvisorChain
import org.springframework.ai.chat.client.advisor.api.BaseAdvisor
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.ai.chat.prompt.PromptTemplate

class ReReadingAdvisor : BaseAdvisor {

    private val DEFAULT_USER_TEXT_ADVISOR = """
    {re2_input_query}
        Read the question again: {re2_input_query}
    """.trimIndent()

    override fun before(
        chatClientRequest: ChatClientRequest,
        advisorChain: AdvisorChain
    ): ChatClientRequest {
        val prompt = chatClientRequest.prompt.contents
        val re2InputQuery = PromptTemplate.builder().template(DEFAULT_USER_TEXT_ADVISOR).build()
            .render(mapOf(Pair("re2_input_query", prompt)))
        val request = chatClientRequest.mutate().prompt(Prompt.builder().content(re2InputQuery).build()).build()
        return request
    }

    override fun after(
        chatClientResponse: ChatClientResponse,
        advisorChain: AdvisorChain
    ): ChatClientResponse {
        return chatClientResponse
    }

    override fun getOrder(): Int = 0
}