package cn.nanosecond.learningspringai.embedding

import org.junit.jupiter.api.Test
import org.springframework.ai.ollama.OllamaEmbeddingModel
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class OllamaEmbeddingTest(
    @Autowired
    private val embeddingModel: OllamaEmbeddingModel
) {

    @Test
    fun testEmbeddingText() {
        val embedded = embeddingModel.embed("我叫王小二")
        println(embedded.size)
        println(embedded.contentToString())
    }
}