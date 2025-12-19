package cn.nanosecond.learningspringai.embedding

import com.alibaba.cloud.ai.dashscope.embedding.DashScopeEmbeddingModel
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class DashscopeEmbeddingTest(
    @Autowired
    private val dashScopeEmbeddingModel: DashScopeEmbeddingModel
) {
    @Test
    fun testEmbeddingText() {
        val embedded = dashScopeEmbeddingModel.embed("我叫王小二")
        println(embedded.size)
        println(embedded.contentToString())
    }
}