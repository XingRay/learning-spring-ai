package cn.nanosecond.learningspringai

import com.alibaba.cloud.ai.dashscope.api.DashScopeAudioSpeechApi
import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioSpeechModel
import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioSpeechOptions
import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioTranscriptionModel
import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioTranscriptionOptions
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageModel
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageOptions
import com.alibaba.dashscope.aigc.videosynthesis.VideoSynthesis
import com.alibaba.dashscope.aigc.videosynthesis.VideoSynthesisParam
import org.junit.jupiter.api.Test
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt
import org.springframework.ai.audio.tts.TextToSpeechPrompt
import org.springframework.ai.chat.messages.UserMessage
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.ai.content.Media
import org.springframework.ai.image.ImagePrompt
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.io.FileSystemResource
import org.springframework.util.MimeTypeUtils
import java.io.File
import java.util.*

@SpringBootTest
class AliTest(
    @Autowired
    private val dashScopeChatModel: DashScopeChatModel,

    @Autowired
    private val dashScopeImageModel: DashScopeImageModel,

    @Autowired
    private val dashScopeAudioSpeechModel: DashScopeAudioSpeechModel,

    @Autowired
    private val dashScopeAudioTranscriptionModel: DashScopeAudioTranscriptionModel,
) {

    @Test
    fun testChat() {
        println(dashScopeChatModel.call("你是谁？"))
    }

    @Test
    fun testImageGeneration() {
        val imageOptions = DashScopeImageOptions.builder()
            .model("wanx2.1-t2i-turbo")
            .build()

        val response = dashScopeImageModel.call(ImagePrompt("小猫咪在玩毛线球", imageOptions))
        val imageUrl = response.result.output.url
        println(imageUrl)
    }

    @Test
    fun testText2Audio() {
        val options = DashScopeAudioSpeechOptions.builder()
//            .model("")
//            .voice("")
//            .speed(1.0)
            .responseFormat(DashScopeAudioSpeechApi.ResponseFormat.MP3)
            .build()
        val response = dashScopeAudioSpeechModel.call(TextToSpeechPrompt("大家好，很高兴和大家见面", options))

        val dir = File(System.getProperty("user.dir")).resolve("tmp")
        if (!dir.exists()) {
            dir.mkdirs()
        }
        val outputFile = File(dir, "${UUID.randomUUID()}.mp3")
        outputFile.outputStream().use { stream ->
            response.results.forEach { speech -> stream.write(speech.output) }
        }
        println(outputFile.absoluteFile)
    }

    @Test
    fun testAudio2Text() {
        val options = DashScopeAudioTranscriptionOptions.builder()
//            .model("")
            .build()
        // 报错
        val response = dashScopeAudioTranscriptionModel.call(
            AudioTranscriptionPrompt(
//                UrlResource(""),
                FileSystemResource("D:\\code\\study\\ai\\learning-spring-ai\\tmp\\dd1afeb9-a1ba-48cf-b070-7da2aef7174e.mp3"),
                options,
            )
        )
        println(response)
    }

    @Test
    fun testMultiModal() {
        val resource = FileSystemResource("E:\\resources\\images\\icon.jpg")
        val media = Media(MimeTypeUtils.IMAGE_JPEG, resource)

        val options = DashScopeChatOptions.builder()
            .multiModel(true)
            .model("qwen-vl-max-latest")
            .build()

        val prompt = Prompt.builder()
            .chatOptions(options)
            .messages(
                UserMessage.builder()
                    .media(media)
                    .text("识别图片")
                    .build()
            )
            .build()

        val response = dashScopeChatModel.call(prompt)
        println(response.result.output.text)
    }

    @Value("\${spring.ai.dashscope.api-key}")
    private lateinit var aliApiKey: String

    @Test
    fun testText2Video() {
        val videoSynthesis = VideoSynthesis()
        val param = VideoSynthesisParam.builder()
            .model("wanx2.1-t2v-turbo")
            .prompt("一只小猫在月光下奔跑")
            .size("1280*720")
            .apiKey(aliApiKey)
            .build()

        val result = videoSynthesis.call(param)
        println(result.output.videoUrl)
    }
}