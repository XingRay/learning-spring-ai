package cn.nanosecond.learningspringai.ai.google

import com.google.genai.Client
import com.google.genai.types.*
import org.springframework.ai.google.genai.GoogleGenAiChatModel
import org.springframework.ai.model.google.genai.autoconfigure.chat.GoogleGenAiConnectionProperties
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class GoogleAiConfiguration {

    @Bean
    fun genAiClient(
        properties: GoogleGenAiConnectionProperties
    ): Client {

        val httpOptions = HttpOptions.builder()
//            .baseUrl("your-own-endpoint.com")
//            .headers(mapOf("key" to "value"))
            .timeout(30000)
            .retryOptions(
                HttpRetryOptions.builder()
                    .attempts(3)
                    .httpStatusCodes(408, 429)
            )
            .build()

        val clientOptions = ClientOptions.builder()
            .maxConnections(64)
            .maxConnectionsPerHost(16)
            .proxyOptions(
                ProxyOptions.builder()
                    .type(ProxyType.Known.HTTP)
                    .host("127.0.0.1")
                    .port(10808)
                    .build()
            )
            .build()
        return Client.builder()
            .apiKey(properties.apiKey)
            .httpOptions(httpOptions)
            .clientOptions(clientOptions)
            .build()
    }

    @Bean
    fun googleGenAiChatModel(
        genAiClient: Client
    ): GoogleGenAiChatModel {
        return GoogleGenAiChatModel.builder()
            .genAiClient(genAiClient)
            .build()
    }
}