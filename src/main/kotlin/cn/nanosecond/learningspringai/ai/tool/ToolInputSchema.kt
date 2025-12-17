package cn.nanosecond.learningspringai.ai.tool

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonValue

enum class ToolType(
    @JsonValue
    val value: String
) {
    OBJECT("object"),
    STRING("string"),
}

data class ToolProperty @JsonCreator constructor(
    val type: ToolType,
    val description: String,
)

data class ToolInputSchema @JsonCreator constructor(
    val type: ToolType,
    val properties: Map<String, ToolProperty>,
    val required: List<String>,
)