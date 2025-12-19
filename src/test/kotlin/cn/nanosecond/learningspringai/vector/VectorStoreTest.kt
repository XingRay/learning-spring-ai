package cn.nanosecond.learningspringai.vector

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel
import com.alibaba.cloud.ai.dashscope.embedding.DashScopeEmbeddingModel
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor
import org.springframework.ai.document.Document
import org.springframework.ai.ollama.OllamaEmbeddingModel
import org.springframework.ai.vectorstore.SearchRequest
import org.springframework.ai.vectorstore.SimpleVectorStore
import org.springframework.ai.vectorstore.VectorStore
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class VectorStoreTest(
    @Autowired
    private val dashScopeEmbeddingModel: DashScopeEmbeddingModel,

    @Autowired
    private val ollamaEmbeddingModel: OllamaEmbeddingModel,

    @Autowired
    private val dashScopeChatModel: DashScopeChatModel,
) {

    private val vectorStore: VectorStore = SimpleVectorStore.builder(ollamaEmbeddingModel).build()
    private val doc1 = Document.builder()
        .text(
            """
                预订航班:
                - 通过我们的网站或移动应用程序预订。
                - 预订时需要全额付款。
                - 确保个人信息（姓名、ID 等）的准确性，因为更正可能会产生 25 的费用。
            """.trimIndent()
        )
        .build()

    private val doc2 = Document.builder()
        .text(
            """
                取消预订:
                - 最晚在航班起飞前 48 小时取消。
                - 取消费用：经济舱 75 美元，豪华经济舱 50 美元，商务舱 25 美元。
                - 退款将在 7 个工作日内处理。
            """.trimIndent()
        )
        .build()

    @BeforeEach
    fun onBeforeEach() {
        vectorStore.add(listOf(doc1, doc2))
    }

    @Test
    fun testSearch() {
        val documents = vectorStore.similaritySearch("退票")
        documents.forEach {
            println("score:${it.score}")
            println("text:${it.text}")
        }
    }

    @Test
    fun testSearchRequest() {
        val searchRequest = SearchRequest.builder()
            .query("退票")
            .topK(1)
            .similarityThreshold(0.5)
            .build()

        val documents = vectorStore.similaritySearch(searchRequest)
        documents.forEach {
            println("score:${it.score}")
            println("text:${it.text}")
        }
    }

    @Test
    fun testChatClientWithVectorStore() {
        val chatClient = ChatClient.builder(dashScopeChatModel)
            .build()

        val message = "退费需要多少费用?"
        val searchRequest = SearchRequest.builder().query(message).topK(5).similarityThreshold(0.3).build()

        chatClient.prompt()
            .advisors(
                SimpleLoggerAdvisor(),
                QuestionAnswerAdvisor.builder(vectorStore)
                    .searchRequest(searchRequest)
                    .build()
            )
            .user("退票需要多少费用").call().content()
    }
}