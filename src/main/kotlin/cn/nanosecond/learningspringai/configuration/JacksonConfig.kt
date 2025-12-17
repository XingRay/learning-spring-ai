package cn.nanosecond.learningspringai.configuration

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.KotlinFeature
import com.fasterxml.jackson.module.kotlin.KotlinModule.Builder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class JacksonConfig {

    @Bean
    fun objectMapper(): ObjectMapper {
        return ObjectMapper().apply {
            // 设置全局的序列化包含规则：仅包含非空值
            setSerializationInclusion(JsonInclude.Include.NON_NULL)
            // 如果你也希望忽略空字符串或空集合，可以使用 NON_EMPTY
            // setSerializationInclusion(JsonInclude.Include.NON_EMPTY)

            configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)

            // 确保注册了 Kotlin 模块，这对正确序列化 Kotlin 数据类至关重要
            registerModule(
                Builder()
                    .withReflectionCacheSize(512)
                    .configure(KotlinFeature.NullToEmptyCollection, false)
                    .configure(KotlinFeature.NullToEmptyMap, false)
                    .configure(KotlinFeature.NullIsSameAsDefault, false)
                    .configure(KotlinFeature.SingletonSupport, false)
                    .configure(KotlinFeature.StrictNullChecks, false)
                    .build()
            )

            registerModule(JavaTimeModule())
            disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)

        }
    }
}