package cn.nanosecond.learningspringai.elt

import org.junit.jupiter.api.Test
import org.springframework.ai.reader.ExtractedTextFormatter
import org.springframework.ai.reader.TextReader
import org.springframework.ai.reader.markdown.MarkdownDocumentReader
import org.springframework.ai.reader.markdown.config.MarkdownDocumentReaderConfig
import org.springframework.ai.reader.pdf.PagePdfDocumentReader
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.io.Resource

@SpringBootTest
class ReaderTest(

) {

    @Test
    fun testReadText(@Value("classpath:rag/北科医疗电子手册.md") resource: Resource) {
        val textReader = TextReader(resource)
        val documents = textReader.read()
        documents.forEach {
            println(it.text)
        }
    }

    @Test
    fun testReadMarkdown(@Value("classpath:rag/北科医疗电子手册.md") resource: Resource) {
        val config = MarkdownDocumentReaderConfig.builder()
            // false:分割线创建新document
            .withHorizontalRuleCreateDocument(true)

            // false:代码创建新document
            .withIncludeCodeBlock(false)

            // false:引用创建新document
            .withIncludeBlockquote(false)

            // 每个document添加的元数据
            .withAdditionalMetadata("filename", resource.filename)
            .build()
        val reader = MarkdownDocumentReader(resource, config)
        val documents = reader.read()
        documents.forEach {
            println(it.text)
        }
    }

    @Test
    fun testReadPdf(@Value("classpath:rag/平安银行股份有限公司2023年半年度报告摘要.pdf") resource: Resource) {
        val config = PdfDocumentReaderConfig.builder()
            .withPageTopMargin(0)
            .withPageExtractedTextFormatter(
                ExtractedTextFormatter.builder()
                    .withNumberOfTopTextLinesToDelete(0)
                    .build()
            )
            .withPagesPerDocument(1)
            .build()

        val reader = PagePdfDocumentReader(resource, config)
        val documents = reader.read()
        documents.forEach {
            println(it.text)
        }
    }

    // 无法读取pdf中的图片中的文本
    @Test
    fun testReadPdfImage(@Value("classpath:rag/北科医疗电子手册.pdf") resource: Resource) {
        val config = PdfDocumentReaderConfig.builder()
            .withPageTopMargin(0)
            .withPageExtractedTextFormatter(
                ExtractedTextFormatter.builder()
                    .withNumberOfTopTextLinesToDelete(0)
                    .build()
            )
            .withPagesPerDocument(1)
            .build()

        val reader = PagePdfDocumentReader(resource, config)
        val documents = reader.read()
        documents.forEach {
            println(it.text)
        }
    }
}