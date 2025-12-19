package cn.nanosecond.learningspringai.elt

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel
import org.junit.jupiter.api.Test
import org.springframework.ai.chat.prompt.PromptTemplate
import org.springframework.ai.model.transformer.KeywordMetadataEnricher
import org.springframework.ai.reader.TextReader
import org.springframework.ai.transformer.splitter.TokenTextSplitter
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.io.Resource

@SpringBootTest
class SplitterTest(
    @Autowired
    private val dashScopeChatModel: DashScopeChatModel
) {

    @Test
    fun testSplitText(@Value("classpath:rag/北科医疗电子手册.md") resource: Resource) {
        val reader = TextReader(resource)
        reader.customMetadata["filename"] = resource.filename

        val documents = reader.read()
        val splitter = TokenTextSplitter(1000, 400, 10, 5000, true)
        val splitDocuments = splitter.apply(documents)
        splitDocuments.forEach {
            println(it.text)
        }

        val promptTemplate = PromptTemplate.builder()
            .template("""
                You are a helpful assistant.
                Answer the question based on the context below.
                If you don't know the answer, just say that you don't know, don't try to make up an answer.
                If the question is not about the context, politely ignore the context and answer the question.
                {context}
                Question: {question}
                """)
            .build()
        val enricher = KeywordMetadataEnricher(dashScopeChatModel, promptTemplate)
        enricher.apply(splitDocuments)

    }
}