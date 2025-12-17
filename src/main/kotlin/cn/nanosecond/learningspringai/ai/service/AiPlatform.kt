package cn.nanosecond.learningspringai.ai.service

import com.fasterxml.jackson.annotation.JsonValue

enum class AiPlatform(
    @JsonValue
    val value: Int
) {
    DASH_SCOPE(1),
    OLLAMA(2),
    DEEPSEEK(3),
}
