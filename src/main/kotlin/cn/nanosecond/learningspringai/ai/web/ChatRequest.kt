package cn.nanosecond.learningspringai.ai.web

import cn.nanosecond.learningspringai.ai.service.ModelOption
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty

data class ChatRequest @JsonCreator constructor(
    @field:JsonProperty("message")
    @param:JsonProperty("message")
    val message: String,

    @field:JsonProperty("model_option")
    @param:JsonProperty("model_option")
    val modelOption: ModelOption
)