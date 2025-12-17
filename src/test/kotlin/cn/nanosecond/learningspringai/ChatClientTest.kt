package cn.nanosecond.learningspringai

import org.junit.jupiter.api.Test
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.client.entity
import org.springframework.ai.chat.model.ChatModel
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class ChatClientTest(
    @Autowired
    @Qualifier("dashScopeChatModel")
    private val chatModel: ChatModel
) {
    private val chatClient: ChatClient = ChatClient.builder(chatModel)
        .defaultAdvisors(SimpleLoggerAdvisor())
        .build()

    @Test
    fun testChatClient() {
        val response = chatClient.prompt()
            .user("你好，你是谁？")
            .call()

        println(response.content())
    }


    @Test
    fun testEntityOutput() {
        val response = chatClient.prompt()
            .system(
                """
                请判断用户信息是否表达了投诉意图?
                请只返回'true'或'false'，不要包含任何其他文字或格式, 如：
                用户：我要投诉
                回复：true
            """.trimIndent()
            )
            .user("你们家的快递迟迟不到,我要退货")
            .call()
            .content()

        println("response: $response")
    }

    data class BoolType(
        val type: Boolean
    )

    @Test
    fun testEntityOutput2() {
        val response = chatClient.prompt()
            .system(
                """
                请判断用户信息是否表达了投诉意图?
                请只返回'true'或'false'，不要包含任何其他文字或格式, 如：
                用户：我要投诉
                回复：true
            """.trimIndent()
            )
            .user("你们家的快递迟迟不到,我要退货")
            .call()
            // entity 方法会自动再输入中添加 context， 要求ai输出 json 格式 {"type": true}
            .entity<BoolType>()

        println("response: $response")
    }

    data class Address(
        //收件人姓名
        val name: String,

        //联系电话
        val phone: String,

        //省
        val province: String,

        // 市
        val city: String,

        // 区/县
        val district: String,

        // 详细地址
        val detail: String,
    )

    @Test
    fun testParseAddress() {
        val system = "请从下面这条文本中提取收货信息"
        val addressText = "收货人:张三，电话13588888888，地址:浙江省杭州市西湖区文一西路100号8幢202室"

        val response = chatClient.prompt()
            .system(system)
            .user(addressText)
            .call()
            .entity<Address>()

        println("response: $response")
    }
}